package com.test1;

public class PolicyFilePlanTemplate {
	private long templateId;
	private String templateName;
	private String description;
	private String defaultClassificationLevel;
	private long defaultRetentionPeriodDays;
	private String applicableDocumentTypes;
	private String mandatoryFields;
	private String versionNumber;
	private String templateStatus;
	private long usageCount;
	private String notes;

	public PolicyFilePlanTemplate() {

	}

	public PolicyFilePlanTemplate(long templateId, String templateName, String description,
			String defaultClassificationLevel, long defaultRetentionPeriodDays, String applicableDocumentTypes,
			String mandatoryFields, String versionNumber, String templateStatus, long usageCount, String notes) {
		super();
		this.templateId = templateId;
		this.templateName = templateName;
		this.description = description;
		this.defaultClassificationLevel = defaultClassificationLevel;
		this.defaultRetentionPeriodDays = defaultRetentionPeriodDays;
		this.applicableDocumentTypes = applicableDocumentTypes;
		this.mandatoryFields = mandatoryFields;
		this.versionNumber = versionNumber;
		this.templateStatus = templateStatus;
		this.usageCount = usageCount;
		this.notes = notes;
	}

	public long getTemplateId() {
		return templateId;
	}

	public void setTemplateId(long templateId) {
		this.templateId = templateId;
	}

	public String getTemplateName() {
		return templateName;
	}

	public void setTemplateName(String templateName) {
		this.templateName = templateName;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public String getDefaultClassificationLevel() {
		return defaultClassificationLevel;
	}

	public void setDefaultClassificationLevel(String defaultClassificationLevel) {
		this.defaultClassificationLevel = defaultClassificationLevel;
	}

	public long getDefaultRetentionPeriodDays() {
		return defaultRetentionPeriodDays;
	}

	public void setDefaultRetentionPeriodDays(long defaultRetentionPeriodDays) {
		this.defaultRetentionPeriodDays = defaultRetentionPeriodDays;
	}

	public String getApplicableDocumentTypes() {
		return applicableDocumentTypes;
	}

	public void setApplicableDocumentTypes(String applicableDocumentTypes) {
		this.applicableDocumentTypes = applicableDocumentTypes;
	}

	public String getMandatoryFields() {
		return mandatoryFields;
	}

	public void setMandatoryFields(String mandatoryFields) {
		this.mandatoryFields = mandatoryFields;
	}

	public String getVersionNumber() {
		return versionNumber;
	}

	public void setVersionNumber(String versionNumber) {
		this.versionNumber = versionNumber;
	}

	public String getTemplateStatus() {
		return templateStatus;
	}

	public void setTemplateStatus(String templateStatus) {
		this.templateStatus = templateStatus;
	}

	public long getUsageCount() {
		return usageCount;
	}

	public void setUsageCount(long usageCount) {
		this.usageCount = usageCount;
	}

	public String getNotes() {
		return notes;
	}

	public void setNotes(String notes) {
		this.notes = notes;
	}

}
