create table if not exists policy_file_plan(
file_plan_id bigint not null,
policy_id varchar(255) null,
policy_name varchar(255) null,
classification_level varchar(255) null,
retention_period_days bigint null,
applicable_departments varchar(255) null,
approval_status varchar(255) null,
approved_by varchar(255) null,
approved_string varchar(255) null,
effective_from_string varchar(255) null,
effective_to_string varchar(255) null,
version_number varchar(255) null,
constraint policy_file_plan_pk primary key(file_plan_id));