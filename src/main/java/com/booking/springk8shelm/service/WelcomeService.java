package com.booking.springk8shelm.service;

import org.springframework.stereotype.Service;

@Service
public class WelcomeService {

    public String welcome() {
        return "🟢  Welcome to Spring K8S HELM! ..😆";
    }
}
