package com.lab.controller;

import com.lab.common.R;
import com.lab.entity.Equipment;
import com.lab.service.EquipmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

/**
 * 设备查询与借用。
 *
 * 改造点：
 * 只是删掉了 @CrossOrigin(origins = "http://localhost:5174")，跨域改由 CorsConfig 统一处理。
 * 业务逻辑（行锁 + 事务扣库存）保持原样，这是这个项目最值得讲的地方。
 */
@RestController
@RequestMapping("/api/equipment")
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
