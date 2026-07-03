package com.example.bedrock.service


import com.example.bedrock.repository.Repository
import com.example.bedrock.repository.RequestData
import org.springframework.stereotype.Service

@Service
class Service (private val repository: Repository): ServiceHandler{
 override fun createData(reqData: RequestData) {
     repository.save(reqData)
 }
}