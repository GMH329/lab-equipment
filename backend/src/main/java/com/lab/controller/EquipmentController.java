package com.lab.controller;

import com.lab.common.R;
import com.lab.entity.Equipment;
import com.lab.service.EquipmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/equipment")
@CrossOrigin(origins = "http://localhost:5174")
public class EquipmentController {

    @Autowired
    private EquipmentService equipmentService;

    @GetMapping("/list")
    public R<List<Equipment>> list() {
        return R.ok(equipmentService.list());
    }

    @PostMapping("/borrow/{id}")
    public R<String> borrow(@PathVariable Long id) {
        boolean success = equipmentService.borrowEquipment(id);
        if (success) {
            return R.ok("借用成功，等待审批");
        }
        return R.error("设备已被借完");
    }
}