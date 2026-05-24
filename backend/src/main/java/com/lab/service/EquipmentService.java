package com.lab.service;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.lab.entity.Equipment;
import com.lab.mapper.EquipmentMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class EquipmentService extends ServiceImpl<EquipmentMapper, Equipment> {

    @Autowired
    private EquipmentMapper equipmentMapper;

    @Transactional
    public boolean borrowEquipment(Long equipmentId) {
        Equipment equipment = equipmentMapper.selectForUpdate(equipmentId);
        if (equipment == null || equipment.getAvailableCount() <= 0) {
            return false;
        }
        equipment.setAvailableCount(equipment.getAvailableCount() - 1);
        if (equipment.getAvailableCount() == 0) {
            equipment.setStatus(2);
        }
        return this.updateById(equipment);
    }
}