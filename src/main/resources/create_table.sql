drop table if exists `trace_record`;
create table `trace_record` (
	`bsn_no` char(16) not null comment '业务号',
	`seq_no` char(4) not null comment '序列号',
	`log_level` varchar(8) not null comment '日志级别',
	`desc_info` varchar(255) not null comment '描述信息',
	`error_stack` text default null comment '异常堆栈',
	`time_insert` datetime(3) not null comment '插入时间',
	`time_update` datetime(3) not null comment '更新时间',
	PRIMARY KEY (`bsn_no`, `seq_no`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='日志表';

drop table if exists `user_info`;
create table `user_info` (
	`user_id` char(8) not null comment '用户id',
	`user_name` varchar(32) not null comment '用户名称',
	`user_pwd` char(64) not null comment '用户密码',
	`role_type` varchar(8) not null comment '角色类型',
	`time_insert` datetime(3) not null comment '插入时间',
	`time_update` datetime(3) not null comment '更新时间',
	PRIMARY KEY (`user_id`),
	UNIQUE KEY `u_n_uk` (`user_name`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='用户信息表';

drop table if exists `resource_info`;
create table `resource_info` (
	`res_id` char(64) not null comment '资源id',
	`res_name` varchar(255) not null comment '资源名称',
	`res_type` varchar(8) not null comment '资源类型',
	`parent_id` char(64) not null comment '父资源id',
	`src_path` text not null comment '源头路径',
	`tar_path` text not null comment '目标路径',
	`res_status` varchar(8) not null comment '资源状态',
	`scene_proc` char(8) not null comment '场景处理',
	`owner_id` char(8) not null comment '拥有者id',
	`time_insert` datetime(3) not null comment '插入时间',
	`time_update` datetime(3) not null comment '更新时间',
	PRIMARY KEY (`res_id`),
	KEY `p_i_k` (`parent_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='资源信息表';
