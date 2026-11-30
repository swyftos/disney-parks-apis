package com.coroutines.sse.models;

import com.coroutines.InMobileRootLogCallback;
import com.coroutines.MMEConstants;
import java.util.List;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerialName;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0081\b\u0018\u0000 32\u00020\u0001:\u000223Bg\b\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0001\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0001\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0001\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0001\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0001\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\u0010\b\u0001\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0002\u0010\u000eBG\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u000b¢\u0006\u0002\u0010\u000fJ\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0011\u0010$\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u000bHÆ\u0003JW\u0010%\u001a\u00020\u00002\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00052\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u000bHÆ\u0001J\u0013\u0010&\u001a\u00020'2\b\u0010(\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010)\u001a\u00020\u0003HÖ\u0001J\t\u0010*\u001a\u00020\u0005HÖ\u0001J!\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020\u00002\u0006\u0010.\u001a\u00020/2\u0006\u00100\u001a\u000201HÇ\u0001R$\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001e\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0014\u0010\u0011\u001a\u0004\b\u0015\u0010\u0016R\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0017\u0010\u0011\u001a\u0004\b\u0018\u0010\u0016R\u001e\u0010\b\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0019\u0010\u0011\u001a\u0004\b\u001a\u0010\u0016R\u001e\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u001b\u0010\u0011\u001a\u0004\b\u001c\u0010\u0016R\u001e\u0010\t\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u001d\u0010\u0011\u001a\u0004\b\u001e\u0010\u0016¨\u00064"}, d2 = {"Lcom/inmobile/sse/models/RootModel;", MMEConstants.EMPTY, "seen1", MMEConstants.EMPTY, "rootStatus", MMEConstants.EMPTY, "rootReasonCode", "sdkVersion", "rootVersion", "sigFileVersion", "rootList", MMEConstants.EMPTY, "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getRootList$annotations", "()V", "getRootList", "()Ljava/util/List;", "getRootReasonCode$annotations", "getRootReasonCode", "()Ljava/lang/String;", "getRootStatus$annotations", "getRootStatus", "getRootVersion$annotations", "getRootVersion", "getSdkVersion$annotations", "getSdkVersion", "getSigFileVersion$annotations", "getSigFileVersion", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", MMEConstants.EMPTY, "other", "hashCode", "toString", "write$Self", MMEConstants.EMPTY, "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "$serializer", "Companion", "sse_stNormalRelease"}, k = 1, mv = {1, 8, InMobileRootLogCallback.f2004420442}, xi = 48)
@Serializable
public final /* data */ class RootModel {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;

    /* JADX INFO: renamed from: р044004400440ррр, reason: contains not printable characters */
    public static int f791044004400440 = 1;

    /* JADX INFO: renamed from: р04400440рррр, reason: contains not printable characters */
    public static int f79204400440 = 28;

    /* JADX INFO: renamed from: рр04400440ррр, reason: contains not printable characters */
    public static int f79304400440 = 2;

    /* JADX INFO: renamed from: ррр0440ррр, reason: contains not printable characters */
    public static int f7940440;
    private final List<String> rootList;
    private final String rootReasonCode;
    private final String rootStatus;
    private final String rootVersion;
    private final String sdkVersion;
    private final String sigFileVersion;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001¨\u0006\u0006"}, d2 = {"Lcom/inmobile/sse/models/RootModel$Companion;", MMEConstants.EMPTY, "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/inmobile/sse/models/RootModel;", "sse_stNormalRelease"}, k = 1, mv = {1, 8, InMobileRootLogCallback.f2004420442}, xi = 48)
    public static final class Companion {

        /* JADX INFO: renamed from: р04400440рр0440р, reason: contains not printable characters */
        public static int f799044004400440 = 1;

        /* JADX INFO: renamed from: р0440р0440р0440р, reason: contains not printable characters */
        public static int f800044004400440 = 1;

        /* JADX INFO: renamed from: р0440рр04400440р, reason: contains not printable characters */
        public static int f801044004400440 = 2;

        /* JADX INFO: renamed from: ррр0440р0440р, reason: contains not printable characters */
        public static int f80204400440;

        private Companion() {
        }

        /* JADX INFO: renamed from: р044004400440р0440р, reason: contains not printable characters */
        public static int m8790440044004400440() {
            return 30;
        }

        /* JADX INFO: renamed from: рр04400440р0440р, reason: contains not printable characters */
        public static int m880044004400440() {
            return 2;
        }

        /* JADX INFO: renamed from: рррр04400440р, reason: contains not printable characters */
        public static int m88104400440() {
            return 1;
        }

        public final KSerializer<RootModel> serializer() {
            RootModel$$serializer rootModel$$serializer = RootModel$$serializer.INSTANCE;
            int i = f799044004400440;
            if (((f800044004400440 + i) * i) % m880044004400440() != f80204400440) {
                f799044004400440 = 34;
                f80204400440 = 18;
            }
            int iM8790440044004400440 = m8790440044004400440();
            if ((iM8790440044004400440 * (m88104400440() + iM8790440044004400440)) % f801044004400440 != 0) {
                f799044004400440 = m8790440044004400440();
                f80204400440 = 87;
            }
            return rootModel$$serializer;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        Companion companion = new Companion(null);
        int i = f79204400440;
        int iM87004400440 = i * (m87004400440() + i);
        int i2 = f79304400440;
        if (iM87004400440 % i2 != 0) {
            f79204400440 = 62;
            f7940440 = 7;
        }
        int i3 = f79204400440;
        if ((i3 * (f791044004400440 + i3)) % i2 != 0) {
            f79204400440 = m8730440();
            f7940440 = 15;
        }
        INSTANCE = companion;
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = MMEConstants.EMPTY, imports = {}))
    public /* synthetic */ RootModel(int i, @SerialName("root_status_code") String str, @SerialName("root_status_reason_code") String str2, @SerialName("sdk_version") String str3, @SerialName("root_version") String str4, @SerialName("sigfile_version") String str5, @SerialName("root_list") List list, SerializationConstructorMarker serializationConstructorMarker) {
        if (63 != (i & 63)) {
            PluginExceptionsKt.throwMissingFieldException(i, 63, RootModel$$serializer.INSTANCE.getDescriptor());
        }
        this.rootStatus = str;
        this.rootReasonCode = str2;
        this.sdkVersion = str3;
        this.rootVersion = str4;
        this.sigFileVersion = str5;
        this.rootList = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RootModel copy$default(RootModel rootModel, String str, String str2, String str3, String str4, String str5, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = rootModel.rootStatus;
        }
        if ((i & 2) != 0) {
            str2 = rootModel.rootReasonCode;
        }
        int i2 = f79204400440;
        if ((i2 * (f791044004400440 + i2)) % f79304400440 != 0) {
            f79204400440 = m8730440();
            f7940440 = m8730440();
        }
        if ((i & 4) != 0) {
            str3 = rootModel.sdkVersion;
        }
        if (((f79204400440 + m87004400440()) * f79204400440) % f79304400440 != m87104400440()) {
            f79204400440 = m8730440();
            f7940440 = 68;
        }
        if ((i & 8) != 0) {
            str4 = rootModel.rootVersion;
        }
        if ((i & 16) != 0) {
            str5 = rootModel.sigFileVersion;
        }
        if ((i & 32) != 0) {
            list = rootModel.rootList;
        }
        String str6 = str5;
        List list2 = list;
        return rootModel.copy(str, str2, str3, str4, str6, list2);
    }

    @SerialName("root_list")
    public static /* synthetic */ void getRootList$annotations() {
    }

    @SerialName("root_status_reason_code")
    public static /* synthetic */ void getRootReasonCode$annotations() {
        int i = f79204400440;
        if (((f791044004400440 + i) * i) % f79304400440 != f7940440) {
            f79204400440 = m8730440();
            f7940440 = 24;
        }
    }

    @SerialName("root_status_code")
    public static /* synthetic */ void getRootStatus$annotations() {
        int i = f79204400440;
        if ((i * (f791044004400440 + i)) % f79304400440 != 0) {
            f79204400440 = m8730440();
            f7940440 = 73;
        }
    }

    @SerialName("root_version")
    public static /* synthetic */ void getRootVersion$annotations() {
    }

    @SerialName("sdk_version")
    public static /* synthetic */ void getSdkVersion$annotations() {
        int i = f79204400440;
        if (((f791044004400440 + i) * i) % f79304400440 != m87104400440()) {
            f79204400440 = m8730440();
            f7940440 = m8730440();
        }
    }

    @SerialName("sigfile_version")
    public static /* synthetic */ void getSigFileVersion$annotations() {
    }

    @JvmStatic
    public static final void write$Self(RootModel self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Intrinsics.checkNotNullParameter(self, "self");
        Intrinsics.checkNotNullParameter(output, "output");
        Intrinsics.checkNotNullParameter(serialDesc, "serialDesc");
        int i = f79204400440;
        if ((i * (f791044004400440 + i)) % f79304400440 != 0) {
            f79204400440 = m8730440();
            f7940440 = 43;
        }
        StringSerializer stringSerializer = StringSerializer.INSTANCE;
        output.encodeNullableSerializableElement(serialDesc, 0, stringSerializer, self.rootStatus);
        output.encodeNullableSerializableElement(serialDesc, 1, stringSerializer, self.rootReasonCode);
        output.encodeNullableSerializableElement(serialDesc, 2, stringSerializer, self.sdkVersion);
        String str = self.rootVersion;
        if (((m8730440() + f791044004400440) * m8730440()) % m87204400440() != f7940440) {
            f79204400440 = 24;
            f7940440 = m8730440();
        }
        output.encodeNullableSerializableElement(serialDesc, 3, stringSerializer, str);
        output.encodeNullableSerializableElement(serialDesc, 4, stringSerializer, self.sigFileVersion);
        output.encodeNullableSerializableElement(serialDesc, 5, new ArrayListSerializer(stringSerializer), self.rootList);
    }

    /* JADX INFO: renamed from: р0440р0440ррр, reason: contains not printable characters */
    public static int m87004400440() {
        return 1;
    }

    /* JADX INFO: renamed from: р0440рр0440рр, reason: contains not printable characters */
    public static int m87104400440() {
        return 0;
    }

    /* JADX INFO: renamed from: рр0440р0440рр, reason: contains not printable characters */
    public static int m87204400440() {
        return 2;
    }

    /* JADX INFO: renamed from: рррр0440рр, reason: contains not printable characters */
    public static int m8730440() {
        return 60;
    }

    public final String component1() {
        int i = f79204400440;
        int i2 = f791044004400440;
        int i3 = f79304400440;
        int i4 = ((i + i2) * i) % i3;
        int i5 = f7940440;
        if (((i2 + i) * i) % i3 != i5) {
            f79204400440 = 5;
            f7940440 = m8730440();
        }
        if (i4 != i5) {
            f79204400440 = m8730440();
            f7940440 = m8730440();
        }
        return this.rootStatus;
    }

    public final String component2() {
        String str = this.rootReasonCode;
        int i = f79204400440;
        if (((f791044004400440 + i) * i) % f79304400440 != f7940440) {
            if (((m8730440() + f791044004400440) * m8730440()) % f79304400440 != f7940440) {
                f79204400440 = 33;
                f7940440 = 86;
            }
            f79204400440 = m8730440();
            f7940440 = m8730440();
        }
        return str;
    }

    public final String component3() {
        int i = f79204400440;
        if (((f791044004400440 + i) * i) % f79304400440 != f7940440) {
            if (((m8730440() + f791044004400440) * m8730440()) % m87204400440() != f7940440) {
                f79204400440 = m8730440();
                f7940440 = m8730440();
            }
            f79204400440 = m8730440();
            f7940440 = 61;
        }
        return this.sdkVersion;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getRootVersion() {
        return this.rootVersion;
    }

    public final String component5() {
        int i = f79204400440;
        if ((i * (f791044004400440 + i)) % f79304400440 != 0) {
            int iM8730440 = m8730440();
            int i2 = f79204400440;
            if (((f791044004400440 + i2) * i2) % f79304400440 != f7940440) {
                f79204400440 = 70;
                f7940440 = 39;
            }
            f79204400440 = iM8730440;
            f7940440 = 51;
        }
        return this.sigFileVersion;
    }

    public final List<String> component6() {
        List<String> list = this.rootList;
        if (((m8730440() + f791044004400440) * m8730440()) % f79304400440 != m87104400440()) {
            f79204400440 = m8730440();
            f7940440 = m8730440();
        }
        int i = f79204400440;
        if (((f791044004400440 + i) * i) % f79304400440 != f7940440) {
            f79204400440 = m8730440();
            f7940440 = m8730440();
        }
        return list;
    }

    public final RootModel copy(String rootStatus, String rootReasonCode, String sdkVersion, String rootVersion, String sigFileVersion, List<String> rootList) {
        RootModel rootModel = new RootModel(rootStatus, rootReasonCode, sdkVersion, rootVersion, sigFileVersion, rootList);
        int i = f79204400440;
        if (((f791044004400440 + i) * i) % f79304400440 != f7940440) {
            f79204400440 = m8730440();
            f7940440 = 13;
        }
        int i2 = f79204400440;
        if ((i2 * (f791044004400440 + i2)) % f79304400440 != 0) {
            f79204400440 = m8730440();
            f7940440 = 44;
        }
        return rootModel;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RootModel)) {
            return false;
        }
        RootModel rootModel = (RootModel) other;
        if (!Intrinsics.areEqual(this.rootStatus, rootModel.rootStatus) || !Intrinsics.areEqual(this.rootReasonCode, rootModel.rootReasonCode)) {
            return false;
        }
        String str = this.sdkVersion;
        String str2 = rootModel.sdkVersion;
        if (((m8730440() + f791044004400440) * m8730440()) % f79304400440 != f7940440) {
            f79204400440 = 14;
            f7940440 = 36;
        }
        if (!Intrinsics.areEqual(str, str2) || !Intrinsics.areEqual(this.rootVersion, rootModel.rootVersion) || !Intrinsics.areEqual(this.sigFileVersion, rootModel.sigFileVersion)) {
            return false;
        }
        if (Intrinsics.areEqual(this.rootList, rootModel.rootList)) {
            return true;
        }
        int iM8730440 = m8730440();
        if ((iM8730440 * (m87004400440() + iM8730440)) % f79304400440 != 0) {
            f79204400440 = 58;
            f7940440 = m8730440();
        }
        return false;
    }

    public final List<String> getRootList() {
        int i = f79204400440;
        if ((i * (f791044004400440 + i)) % f79304400440 != 0) {
            f79204400440 = 68;
            f7940440 = 90;
        }
        if (((m8730440() + f791044004400440) * m8730440()) % f79304400440 != f7940440) {
            f79204400440 = m8730440();
            f7940440 = 80;
        }
        return this.rootList;
    }

    public final String getRootReasonCode() {
        String str = this.rootReasonCode;
        int i = f79204400440;
        if (((f791044004400440 + i) * i) % f79304400440 != m87104400440()) {
            f79204400440 = 96;
            f7940440 = 18;
            if (((f791044004400440 + 96) * 96) % m87204400440() != f7940440) {
                f79204400440 = 61;
                f7940440 = m8730440();
            }
        }
        return str;
    }

    public final String getRootStatus() {
        int i = f79204400440;
        if (((f791044004400440 + i) * i) % f79304400440 != f7940440) {
            f79204400440 = 68;
            f7940440 = m8730440();
        }
        if (((f79204400440 + m87004400440()) * f79204400440) % f79304400440 != f7940440) {
            f79204400440 = 59;
            f7940440 = 75;
        }
        return this.rootStatus;
    }

    public final String getRootVersion() {
        int i = f79204400440;
        int i2 = f791044004400440;
        int i3 = f79304400440;
        int i4 = ((i + i2) * i) % i3;
        int i5 = f7940440;
        if (i4 != i5) {
            if (((i2 + i) * i) % i3 != i5) {
                f79204400440 = 65;
                f7940440 = 45;
            }
            f79204400440 = 15;
            f7940440 = 71;
        }
        return this.rootVersion;
    }

    public final String getSdkVersion() {
        if (((f79204400440 + m87004400440()) * f79204400440) % f79304400440 != f7940440) {
            f79204400440 = 38;
            f7940440 = m8730440();
            int i = f79204400440;
            if ((i * (m87004400440() + i)) % f79304400440 != 0) {
                f79204400440 = m8730440();
                f7940440 = m8730440();
            }
        }
        return this.sdkVersion;
    }

    public final String getSigFileVersion() {
        int i = f79204400440;
        int i2 = f791044004400440;
        int i3 = i * (i + i2);
        int i4 = f79304400440;
        if (i3 % i4 != 0) {
            f79204400440 = 18;
            f7940440 = 77;
            if ((18 * (i2 + 18)) % i4 != 0) {
                f79204400440 = 72;
                f7940440 = m8730440();
            }
        }
        return this.sigFileVersion;
    }

    public int hashCode() {
        int iHashCode;
        int iHashCode2;
        String str = this.rootStatus;
        if (str == null) {
            iHashCode = 0;
        } else {
            iHashCode = str.hashCode();
            if (((m8730440() + m87004400440()) * m8730440()) % f79304400440 != f7940440) {
                f79204400440 = m8730440();
                f7940440 = m8730440();
            }
        }
        int i = iHashCode * 31;
        String str2 = this.rootReasonCode;
        int iHashCode3 = (i + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.sdkVersion;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.rootVersion;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.sigFileVersion;
        if (str5 == null) {
            int i2 = f79204400440;
            if (((f791044004400440 + i2) * i2) % m87204400440() != f7940440) {
                f79204400440 = 55;
                f7940440 = 81;
            }
            iHashCode2 = 0;
        } else {
            iHashCode2 = str5.hashCode();
        }
        int i3 = (iHashCode5 + iHashCode2) * 31;
        List<String> list = this.rootList;
        return i3 + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        String str = this.rootStatus;
        String str2 = this.rootReasonCode;
        String str3 = this.sdkVersion;
        String str4 = this.rootVersion;
        String str5 = this.sigFileVersion;
        int i = f79204400440;
        int i2 = f791044004400440;
        if (((m8730440() + f791044004400440) * m8730440()) % f79304400440 != m87104400440()) {
            f79204400440 = 66;
            f7940440 = m8730440();
        }
        if (((i + i2) * f79204400440) % f79304400440 != f7940440) {
            f79204400440 = 37;
            f7940440 = m8730440();
        }
        return "RootModel(rootStatus=" + str + ", rootReasonCode=" + str2 + ", sdkVersion=" + str3 + ", rootVersion=" + str4 + ", sigFileVersion=" + str5 + ", rootList=" + this.rootList + ")";
    }

    public RootModel(String str, String str2, String str3, String str4, String str5, List<String> list) {
        this.rootStatus = str;
        this.rootReasonCode = str2;
        this.sdkVersion = str3;
        this.rootVersion = str4;
        this.sigFileVersion = str5;
        this.rootList = list;
    }
}
