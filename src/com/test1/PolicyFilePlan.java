package com.test1;

public class PolicyFilePlan {
	private long filePlanId;
	private String policyId;
	private String policyName;
	private String classificationLevel;
	private long retentionPeriodDays;
	private String applicableDepartments;
	private String approvalStatus;
	private String approvedBy;
	private String approvedString;
	private String effectiveFromString;
	private String effectiveToString;
	private String versionNumber;

	public PolicyFilePlan() {

	}

	public PolicyFilePlan(long filePlanId, String policyId, String policyName, String classificationLevel,
			long retentionPeriodDays, String applicableDepartments, String approvalStatus, String approvedBy,
			String approvedString, String effectiveFromString, String effectiveToString, String versionNumber) {
		super();
		this.filePlanId = filePlanId;
		this.policyId = policyId;
		this.policyName = policyName;
		this.classificationLevel = classificationLevel;
		this.retentionPeriodDays = retentionPeriodDays;
		this.applicableDepartments = applicableDepartments;
		this.approvalStatus = approvalStatus;
		this.approvedBy = approvedBy;
		this.approvedString = approvedString;
		this.effectiveFromString = effectiveFromString;
		this.effectiveToString = effectiveToString;
		this.versionNumber = versionNumber;
	}

	public long getFilePlanId() {
		return filePlanId;
	}

	public void setFilePlanId(long filePlanId) {
		this.filePlanId = filePlanId;
	}

	public String getPolicyId() {
		return policyId;
	}

	public void setPolicyId(String policyId) {
		this.policyId = policyId;
	}

	public String getPolicyName() {
		return policyName;
	}

	public void setPolicyName(String policyName) {
		this.policyName = policyName;
	}

	public String getClassificationLevel() {
		return classificationLevel;
	}

	public void setClassificationLevel(String classificationLevel) {
		this.classificationLevel = classificationLevel;
	}

	public long getRetentionPeriodDays() {
		return retentionPeriodDays;
	}

	public void setRetentionPeriodDays(long retentionPeriodDays) {
		this.retentionPeriodDays = retentionPeriodDays;
	}

	public String getApplicableDepartments() {
		return applicableDepartments;
	}

	public void setApplicableDepartments(String applicableDepartments) {
		this.applicableDepartments = applicableDepartments;
	}

	public String getApprovalStatus() {
		return approvalStatus;
	}

	public void setApprovalStatus(String approvalStatus) {
		this.approvalStatus = approvalStatus;
	}

	public String getApprovedBy() {
		return approvedBy;
	}

	public void setApprovedBy(String approvedBy) {
		this.approvedBy = approvedBy;
	}

	public String getApprovedString() {
		return approvedString;
	}

	public void setApprovedString(String approvedString) {
		this.approvedString = approvedString;
	}

	public String getEffectiveFromString() {
		return effectiveFromString;
	}

	public void setEffectiveFromString(String effectiveFromString) {
		this.effectiveFromString = effectiveFromString;
	}

	public String getEffectiveToString() {
		return effectiveToString;
	}

	public void setEffectiveToString(String effectiveToString) {
		this.effectiveToString = effectiveToString;
	}

	public String getVersionNumber() {
		return versionNumber;
	}

	public void setVersionNumber(String versionNumber) {
		this.versionNumber = versionNumber;
	}

}
