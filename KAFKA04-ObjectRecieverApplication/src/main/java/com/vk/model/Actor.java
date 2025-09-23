package com.vk.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor

public class Actor {
private Integer aid;
private String aname;
private String address;
private Double fee;
}
