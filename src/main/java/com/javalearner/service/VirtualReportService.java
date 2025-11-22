package com.javalearner.service;

import com.javalearner.entity.Customer;
import com.javalearner.repository.CustomerRepository;
import com.javalearner.util.CsvReportUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

@Service
public class VirtualReportService {

    Logger log = LoggerFactory.getLogger(VirtualReportService.class);

    @Autowired
    private CustomerRepository customerRepository;

    @Autowired
    private Executor virtualThreadExecutor;

    public void generateReportForRegion(String region) {

        virtualThreadExecutor.execute(() ->{
            log.info("generating report for region: {} | {}", region, Thread.currentThread());
            List<Customer> customers = customerRepository.findByRegion(region);//1
            try {
                CsvReportUtil.writeCustomersToCsv("simple_" + region, customers);//2
            } catch (Exception e) {
                System.out.println("❌ Error writing report for region: " + region);
            }
        });

    }
}
