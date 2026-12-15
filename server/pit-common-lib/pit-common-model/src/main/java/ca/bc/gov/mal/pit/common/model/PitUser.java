package ca.bc.gov.mal.pit.common.model;

import java.util.Map;
import java.util.Set;

// TODO: Many of these attributes appear to be unused, so can probably be removed.
public class PitUser {

	private String clientAppCode;
	private String clientId;
	private String userId;	
	private String userTypeCode;
	private String userGuid;
	private String givenName;
	private String familyName;
	private Long onBehalfOfOrganizationId;
	private String onBehalfOfOrganizationCode;
	private String onBehalfOfOrganizationName;
	private Map<String, String> onBehalfOfOrganizationAdditionalInfo;
	private String businessNumber;
	private String businessGuid;
	private Set<String> authorities;
	

	public PitUser(String clientAppCode, 
			       String clientId, 
			       String userId, 
			       String userTypeCode, 
			       String userGuid,
			       String givenName, 
			       String familyName, 
			       Long onBehalfOfOrganizationId, 
			       String onBehalfOfOrganizationCode,
			       String onBehalfOfOrganizationName, 
			       Map<String, String> onBehalfOfOrganizationAdditionalInfo,
			       String businessNumber, 
			       String businessGuid, 
			       Set<String> authorities
	) {
		this.clientAppCode = clientAppCode;
		this.clientId = clientId;
		this.userId = userId;
		this.userTypeCode = userTypeCode;
		this.userGuid = userGuid;
		this.givenName = givenName;
		this.familyName = familyName;
		this.onBehalfOfOrganizationId = onBehalfOfOrganizationId;
		this.onBehalfOfOrganizationCode = onBehalfOfOrganizationCode;
		this.onBehalfOfOrganizationName = onBehalfOfOrganizationName;
		this.onBehalfOfOrganizationAdditionalInfo = onBehalfOfOrganizationAdditionalInfo;
		this.businessNumber = businessNumber;
		this.businessGuid = businessGuid;
		this.authorities = authorities;
	}

	public String getClientAppCode() {
		return this.clientAppCode;
	}
	
	public String getClientId() {
		return this.clientId;
	}
	
	public String getUserId() {
		return this.userId;
	}
	
	public String getUserTypeCode() {
		return this.userTypeCode;
	}
	
	public String getUserGuid() {
		return this.userGuid;
	}
	
	public String getGivenName() {
		return this.givenName;
	}
	
	public String getFamilyName() {
		return this.familyName;
	}

	public Long getOnBehalfOfOrganizationId() {
		return this.onBehalfOfOrganizationId;
	}

	public String getOnBehalfOfOrganizationCode() {
		return this.onBehalfOfOrganizationCode;
	}

	public String getOnBehalfOfOrganizationName() {
		return this.onBehalfOfOrganizationName;
	}

	public Map<String, String> getOnBehalfOfOrganizationAdditionalInfo() {
		return this.onBehalfOfOrganizationAdditionalInfo;
	}

	public String getBusinessNumber() {
		return this.businessNumber;
	}

	public String getBusinessGuid() {
		return this.businessGuid;
	}

	// Changed from WebAdeAuthentication which allowed multiple args, but was never used that way.
	public boolean hasAuthority(String authorityName) {
		return authorities.contains(authorityName);
	}
	
	public boolean isAuthenticatedUser(String userTypeCode, String userGuid) {
		boolean result = false;

		if(getUserTypeCode().equals(userTypeCode) && getUserGuid().equals(userGuid)) {
			
			result = true;
		}

		return result;
	}
}