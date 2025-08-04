package com.first_sb_project.firstproject.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class FirstRestAPI {

    @RequestMapping("/first-api")
    public String firstApiDemo(){
        return "This is the <i>First API</i> written by Me";
    }
 }
