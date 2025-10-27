package com.wecp.medicalequipmentandtrackingsystem.service;


import com.wecp.medicalequipmentandtrackingsystem.entitiy.Equipment;
import com.wecp.medicalequipmentandtrackingsystem.entitiy.Order;
import com.wecp.medicalequipmentandtrackingsystem.repository.EquipmentRepository;
import com.wecp.medicalequipmentandtrackingsystem.repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.persistence.EntityNotFoundException;
import java.util.Date;
import java.util.List;

@Service
public class OrderService {
    @Autowired
    OrderRepository orderRepository;

    @Autowired
    EquipmentRepository equipmentRepository;

    public Order placeeeOrder(Long equipmentId, Order order){
        Equipment checkEquipment= equipmentRepository.findById(equipmentId).get();
        if(checkEquipment==null){
            throw new RuntimeException("No Equipment Found");
        }
        order.setEquipment(checkEquipment);
        return orderRepository.save(order);
    }

    public List<Order> getAllOrders(){
        return orderRepository.findAll();
    }

    public Order updateOrder(Long orderId, String status){
        Order currentOrder= orderRepository.findById(orderId).get();
        if(currentOrder==null){
            throw new RuntimeException("OrderID does not exist");
        }
        currentOrder.setStatus(status);
        return currentOrder;
    }

    public Order getOrderById(Long id){
        return orderRepository.findById(id).get();
    }
}
