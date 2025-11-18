package com.test.mybatis.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

import com.test.mybatis.dto.AddressDTO;

//패키지 스캔과 동일한 역할
@Mapper
public interface AddressMapper {

	String time();

	List<AddressDTO> address();

}






