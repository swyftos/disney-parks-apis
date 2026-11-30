package com.assaabloy.mobilekeys.api;

import com.android.tools.r8.GeneratedOutlineSupport;
import com.assaabloy.mobilekeys.api.tsm.Environment;
import com.assaabloy.mobilekeys.api.util.InputValidator;
import com.assaabloy.seos.access.crypto.EncryptionAlgorithm;
import com.assaabloy.seos.access.crypto.HashAlgorithm;
import com.assaabloy.seos.access.domain.EndpointParameters;
import com.assaabloy.seos.access.domain.SelectionResult;
import com.disney.wdpro.digital_key_core.utils.NewRelicUtils;
import java.util.Date;
import νεββρλνλοϕγώγθθ.ααδδαδδ;
import νεββρλνλοϕγώγθθ.αδαδδαδ;
import νεββρλνλοϕγώγθθ.ϖϖχϖχχϖ;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public class EndpointInfo extends αδαδδαδ {
    public static final String UNPERSONALIZED_ENDPOINT_ID = "0";
    private final String allocatedFileSystemSize;
    private final String availableTransientObjectSpace;
    private final String currentTopOfFileSystem;
    private final EncryptionAlgorithm encryptionAlgorithm;
    private final String endpointAppVersion;
    private final Environment environment;
    private final String fileSystemVersion;
    private final HashAlgorithm hashAlgorithm;
    private final String javaCardVersion;
    private final String mobileKeysAPIVersion;
    private final EndpointOptionFlags optionFlags;
    private final boolean personalized;
    private final String remainingSpaceInEPROM;
    private final String seosId;
    private String stringRepresentation;
    private final String toolsVersion;
    private final String username;

    public EndpointInfo(ααδδαδδ r2, Environment environment, EndpointParameters endpointParameters, SelectionResult selectionResult, String str, ϖϖχϖχχϖ r7) {
        this.mobileKeysAPIVersion = str;
        this.allocatedFileSystemSize = InputValidator.nullSafeToString(endpointParameters.allocatedFileSystemSize());
        this.availableTransientObjectSpace = InputValidator.nullSafeToString(endpointParameters.remainingTransientObjectSpace());
        this.currentTopOfFileSystem = InputValidator.nullSafeToString(endpointParameters.currentTopOfFileSystem());
        this.endpointAppVersion = endpointParameters.seosAppletVersion();
        this.fileSystemVersion = endpointParameters.fileSystemAppletVersion();
        this.javaCardVersion = endpointParameters.javaCardVersion();
        this.optionFlags = new EndpointOptionFlags(endpointParameters.optionFlags());
        this.remainingSpaceInEPROM = InputValidator.nullSafeToString(endpointParameters.remainingEpromSize());
        this.toolsVersion = endpointParameters.toolsAppletVersion();
        this.hashAlgorithm = selectionResult.hashAlgorithm();
        this.encryptionAlgorithm = selectionResult.encryptionAlgorithm();
        if (r2.їїї045704570457ї()) {
            this.personalized = true;
            this.seosId = r2.її0457045704570457ї();
            this.environment = environment;
            Й0419Й04190419Й0419(environment.code());
        } else {
            this.personalized = false;
            this.environment = null;
            this.seosId = UNPERSONALIZED_ENDPOINT_ID;
        }
        this.username = null;
        ЙЙ041904190419Й0419(r7.х04450445х0445х0445(this.seosId));
    }

    private String stringRepresentation() {
        StringBuilder sbAppend = GeneratedOutlineSupport.outline1("EndpointInfo{mobileKeysAPIVersion='").append(this.mobileKeysAPIVersion).append('\'').append(", server='");
        Environment environment = this.environment;
        String strUrl = NewRelicUtils.NULL_STRING;
        StringBuilder sbAppend2 = sbAppend.append(environment != null ? environment.displayName() : NewRelicUtils.NULL_STRING).append('\'').append(", seosId='").append(this.seosId).append('\'').append(", endpointAppVersion='").append(this.endpointAppVersion).append('\'').append(", personalized=").append(this.personalized).append(", username='").append(this.username).append('\'').append(", directDownloadURL='");
        Environment environment2 = this.environment;
        if (environment2 != null) {
            strUrl = environment2.url();
        }
        return sbAppend2.append(strUrl).append('\'').append(", toolsVersion='").append(this.toolsVersion).append('\'').append(", fileSystemVersion='").append(this.fileSystemVersion).append('\'').append(", javaCardVersion='").append(this.javaCardVersion).append('\'').append(", allocatedFileSystemSize='").append(this.allocatedFileSystemSize).append('\'').append(", currentTopOfFileSystem='").append(this.currentTopOfFileSystem).append('\'').append(", remainingSpaceInEPROM='").append(this.remainingSpaceInEPROM).append('\'').append(", availableTransientObjectSpace='").append(this.availableTransientObjectSpace).append('\'').append(", optionFlags=").append(this.optionFlags.toString()).append(", hashAlgorithm=").append(this.hashAlgorithm).append(", encryptionAlgorithm=").append(this.encryptionAlgorithm).append('}').toString();
    }

    public boolean equals(Object obj) {
        if (obj != this) {
            return (obj instanceof EndpointInfo) && toString().equals(obj.toString());
        }
        return true;
    }

    public String getAllocatedFileSystemSize() {
        return this.allocatedFileSystemSize;
    }

    public String getAvailableTransientObjectSpace() {
        return this.availableTransientObjectSpace;
    }

    public String getCurrentTopOfFileSystem() {
        return this.currentTopOfFileSystem;
    }

    public String getDirectDownloadURL() {
        Environment environment = this.environment;
        if (environment != null) {
            return environment.url();
        }
        return null;
    }

    public EncryptionAlgorithm getEncryptionAlgorithm() {
        return this.encryptionAlgorithm;
    }

    public String getEndpointAppVersion() {
        return this.endpointAppVersion;
    }

    public String getFileSystemVersion() {
        return this.fileSystemVersion;
    }

    public HashAlgorithm getHashAlgorithm() {
        return this.hashAlgorithm;
    }

    public String getJavaCardVersion() {
        return this.javaCardVersion;
    }

    public Date getLastServerSyncDate() {
        return super.getLastServerSyncDate();
    }

    public String getMobileKeysAPIVersion() {
        return this.mobileKeysAPIVersion;
    }

    public EndpointOptionFlags getOptionFlags() {
        return this.optionFlags;
    }

    public String getRemainingSpaceInEPROM() {
        return this.remainingSpaceInEPROM;
    }

    public String getSeosId() {
        return this.seosId;
    }

    public String getServer() {
        Environment environment = this.environment;
        if (environment != null) {
            return environment.displayName();
        }
        return null;
    }

    public String getToolsVersion() {
        return this.toolsVersion;
    }

    public String getUsername() {
        return this.username;
    }

    public int hashCode() {
        if (this.stringRepresentation == null) {
            this.stringRepresentation = stringRepresentation();
        }
        return this.stringRepresentation.hashCode();
    }

    public boolean isPersonalized() {
        return this.personalized;
    }

    public String toString() {
        if (this.stringRepresentation == null) {
            this.stringRepresentation = stringRepresentation();
        }
        return this.stringRepresentation;
    }
}
