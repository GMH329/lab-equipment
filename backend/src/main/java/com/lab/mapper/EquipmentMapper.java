package com.lab.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.lab.entity.Equipment;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface EquipmentMapper extends BaseMapper<Equipment> {

    @Select("SELECT * FROM equipment WHERE id = #{id} FOR UPDATE")
    Equipment selectForUpdate(Long id);
}