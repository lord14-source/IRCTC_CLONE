package com.IRCTC.demo.external;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(
        name = "irctc-user",
        url = "${irctc-user.url}"
)
public interface ExternalObjectSvc {

    @GetMapping("/{id}")
    ExternalObject getData(@PathVariable("id") String id);
}
