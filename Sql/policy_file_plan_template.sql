create table if not exists policy_file_plan_template(
template_id bigint not null,
template_name varchar(255) null,
description varchar(255) null,
default_classification_level varchar(255) null,
default_retention_period_days bigint null,
applicable_document_types varchar(255) null,
mandatory_fields varchar(255) null,
version_number varchar(255) null,
template_status varchar(255) null,
usage_count bigint null,
notes varchar(255) null,
constraint policy_file_plan_template_pk primary key(template_id));