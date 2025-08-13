package com.back.domain.member.member.dto

import com.back.domain.member.member.entity.Member
import java.time.LocalDateTime

data class MemberDto(
    val id: Int,
    val createDate: LocalDateTime,
    val modifyDate: LocalDateTime,
    val isAdmin: Boolean,
    val name: String,
    val profileImageUrl: String
) {
    constructor(member: Member) : this (
       id = member.id,
        createDate = member.createDate,
        modifyDate = member.modifyDate,
        name = member.name,
        isAdmin = member.isAdmin,
        profileImageUrl = member.profileImgUrlOrDefault
    )
}
