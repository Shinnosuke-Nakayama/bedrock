package com.example.bedrock.repository

import com.pgvector.PGvector
import jakarta.persistence.*

@Entity
@Table(name = "product")
class RequestData(

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long = 0,

    @Column(name = "abstrack")
    val abstrack: String? = null,

    @Column(name = "request")
    val request: String? = null,

    @Column(name = "abstrack_embedding")
    var abstrackEmbedding: List<Float>? = null,

    @Column(name = "request_embedding")
    var requestEmbedding: List<Float>? = null,

)