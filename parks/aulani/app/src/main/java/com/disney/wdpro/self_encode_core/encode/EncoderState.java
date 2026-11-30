package com.disney.wdpro.self_encode_core.encode;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.adobe.marketing.mobile.internal.CoreConstants;
import com.disney.ore_self_encode_plugin.domain.SelfEncodeEventsKt;
import com.disney.wdpro.self_encode_core.services.dto.self_encode.ErrorModel;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Events.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0006\u0003\u0004\u0005\u0006\u0007\bB\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\u0006\t\n\u000b\f\r\u000e¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/self_encode_core/encode/EncoderState;", "", "()V", "Error", "NfcDisabled", "NoBandAssociated", CoreConstants.Wrapper.Name.NONE, "ServerError", "Success", "Lcom/disney/wdpro/self_encode_core/encode/EncoderState$Error;", "Lcom/disney/wdpro/self_encode_core/encode/EncoderState$NfcDisabled;", "Lcom/disney/wdpro/self_encode_core/encode/EncoderState$NoBandAssociated;", "Lcom/disney/wdpro/self_encode_core/encode/EncoderState$None;", "Lcom/disney/wdpro/self_encode_core/encode/EncoderState$ServerError;", "Lcom/disney/wdpro/self_encode_core/encode/EncoderState$Success;", "self-encode-core_release"}, k = 1, mv = {1, 8, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public abstract class EncoderState {
    public /* synthetic */ EncoderState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* JADX INFO: compiled from: Events.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/self_encode_core/encode/EncoderState$None;", "Lcom/disney/wdpro/self_encode_core/encode/EncoderState;", "()V", "self-encode-core_release"}, k = 1, mv = {1, 8, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public static final class None extends EncoderState {
        public static final None INSTANCE = new None();

        private None() {
            super(null);
        }
    }

    private EncoderState() {
    }

    /* JADX INFO: compiled from: Events.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\u000b\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/self_encode_core/encode/EncoderState$Success;", "Lcom/disney/wdpro/self_encode_core/encode/EncoderState;", SelfEncodeEventsKt.MANUFACTURER_ID_ATTRIBUTE, "", "(Ljava/lang/String;)V", "getMuId", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "self-encode-core_release"}, k = 1, mv = {1, 8, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public static final /* data */ class Success extends EncoderState {
        private final String muId;

        public static /* synthetic */ Success copy$default(Success success, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = success.muId;
            }
            return success.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getMuId() {
            return this.muId;
        }

        public final Success copy(String muId) {
            return new Success(muId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Success) && Intrinsics.areEqual(this.muId, ((Success) other).muId);
        }

        public int hashCode() {
            String str = this.muId;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        public String toString() {
            return "Success(muId=" + this.muId + ")";
        }

        public Success(String str) {
            super(null);
            this.muId = str;
        }

        public final String getMuId() {
            return this.muId;
        }
    }

    /* JADX INFO: compiled from: Events.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/self_encode_core/encode/EncoderState$NfcDisabled;", "Lcom/disney/wdpro/self_encode_core/encode/EncoderState;", "error", "Lcom/disney/wdpro/self_encode_core/services/dto/self_encode/ErrorModel;", "(Lcom/disney/wdpro/self_encode_core/services/dto/self_encode/ErrorModel;)V", "getError", "()Lcom/disney/wdpro/self_encode_core/services/dto/self_encode/ErrorModel;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "self-encode-core_release"}, k = 1, mv = {1, 8, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public static final /* data */ class NfcDisabled extends EncoderState {
        private final ErrorModel error;

        public static /* synthetic */ NfcDisabled copy$default(NfcDisabled nfcDisabled, ErrorModel errorModel, int i, Object obj) {
            if ((i & 1) != 0) {
                errorModel = nfcDisabled.error;
            }
            return nfcDisabled.copy(errorModel);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final ErrorModel getError() {
            return this.error;
        }

        public final NfcDisabled copy(ErrorModel error) {
            Intrinsics.checkNotNullParameter(error, "error");
            return new NfcDisabled(error);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof NfcDisabled) && Intrinsics.areEqual(this.error, ((NfcDisabled) other).error);
        }

        public int hashCode() {
            return this.error.hashCode();
        }

        public String toString() {
            return "NfcDisabled(error=" + this.error + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public NfcDisabled(ErrorModel errorModel) {
            super(null);
            Intrinsics.checkNotNullParameter(errorModel, "error");
            this.error = errorModel;
        }

        public final ErrorModel getError() {
            return this.error;
        }
    }

    /* JADX INFO: compiled from: Events.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0006J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J-\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\b¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/self_encode_core/encode/EncoderState$NoBandAssociated;", "Lcom/disney/wdpro/self_encode_core/encode/EncoderState;", SelfEncodeEventsKt.MANUFACTURER_ID_ATTRIBUTE, "", SelfEncodeEventsKt.VISUAL_ID_ATTRIBUTE, SelfEncodeEventsKt.MEDIA_PRODUCT_ID_ATTRIBUTE, "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getMediaProductId", "()Ljava/lang/String;", "getMuId", "getVisualId", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "self-encode-core_release"}, k = 1, mv = {1, 8, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public static final /* data */ class NoBandAssociated extends EncoderState {
        private final String mediaProductId;
        private final String muId;
        private final String visualId;

        public static /* synthetic */ NoBandAssociated copy$default(NoBandAssociated noBandAssociated, String str, String str2, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                str = noBandAssociated.muId;
            }
            if ((i & 2) != 0) {
                str2 = noBandAssociated.visualId;
            }
            if ((i & 4) != 0) {
                str3 = noBandAssociated.mediaProductId;
            }
            return noBandAssociated.copy(str, str2, str3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getMuId() {
            return this.muId;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getVisualId() {
            return this.visualId;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getMediaProductId() {
            return this.mediaProductId;
        }

        public final NoBandAssociated copy(String muId, String visualId, String mediaProductId) {
            return new NoBandAssociated(muId, visualId, mediaProductId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof NoBandAssociated)) {
                return false;
            }
            NoBandAssociated noBandAssociated = (NoBandAssociated) other;
            return Intrinsics.areEqual(this.muId, noBandAssociated.muId) && Intrinsics.areEqual(this.visualId, noBandAssociated.visualId) && Intrinsics.areEqual(this.mediaProductId, noBandAssociated.mediaProductId);
        }

        public int hashCode() {
            String str = this.muId;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.visualId;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.mediaProductId;
            return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
        }

        public String toString() {
            return "NoBandAssociated(muId=" + this.muId + ", visualId=" + this.visualId + ", mediaProductId=" + this.mediaProductId + ")";
        }

        public final String getMuId() {
            return this.muId;
        }

        public final String getVisualId() {
            return this.visualId;
        }

        public final String getMediaProductId() {
            return this.mediaProductId;
        }

        public NoBandAssociated(String str, String str2, String str3) {
            super(null);
            this.muId = str;
            this.visualId = str2;
            this.mediaProductId = str3;
        }
    }

    /* JADX INFO: compiled from: Events.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/self_encode_core/encode/EncoderState$ServerError;", "Lcom/disney/wdpro/self_encode_core/encode/EncoderState;", "error", "Lcom/disney/wdpro/self_encode_core/services/dto/self_encode/ErrorModel;", "(Lcom/disney/wdpro/self_encode_core/services/dto/self_encode/ErrorModel;)V", "getError", "()Lcom/disney/wdpro/self_encode_core/services/dto/self_encode/ErrorModel;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "self-encode-core_release"}, k = 1, mv = {1, 8, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public static final /* data */ class ServerError extends EncoderState {
        private final ErrorModel error;

        public static /* synthetic */ ServerError copy$default(ServerError serverError, ErrorModel errorModel, int i, Object obj) {
            if ((i & 1) != 0) {
                errorModel = serverError.error;
            }
            return serverError.copy(errorModel);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final ErrorModel getError() {
            return this.error;
        }

        public final ServerError copy(ErrorModel error) {
            Intrinsics.checkNotNullParameter(error, "error");
            return new ServerError(error);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ServerError) && Intrinsics.areEqual(this.error, ((ServerError) other).error);
        }

        public int hashCode() {
            return this.error.hashCode();
        }

        public String toString() {
            return "ServerError(error=" + this.error + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ServerError(ErrorModel errorModel) {
            super(null);
            Intrinsics.checkNotNullParameter(errorModel, "error");
            this.error = errorModel;
        }

        public final ErrorModel getError() {
            return this.error;
        }
    }

    /* JADX INFO: compiled from: Events.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/self_encode_core/encode/EncoderState$Error;", "Lcom/disney/wdpro/self_encode_core/encode/EncoderState;", "error", "Lcom/disney/wdpro/self_encode_core/services/dto/self_encode/ErrorModel;", "(Lcom/disney/wdpro/self_encode_core/services/dto/self_encode/ErrorModel;)V", "getError", "()Lcom/disney/wdpro/self_encode_core/services/dto/self_encode/ErrorModel;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "self-encode-core_release"}, k = 1, mv = {1, 8, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public static final /* data */ class Error extends EncoderState {
        private final ErrorModel error;

        public static /* synthetic */ Error copy$default(Error error, ErrorModel errorModel, int i, Object obj) {
            if ((i & 1) != 0) {
                errorModel = error.error;
            }
            return error.copy(errorModel);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final ErrorModel getError() {
            return this.error;
        }

        public final Error copy(ErrorModel error) {
            Intrinsics.checkNotNullParameter(error, "error");
            return new Error(error);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Error) && Intrinsics.areEqual(this.error, ((Error) other).error);
        }

        public int hashCode() {
            return this.error.hashCode();
        }

        public String toString() {
            return "Error(error=" + this.error + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Error(ErrorModel errorModel) {
            super(null);
            Intrinsics.checkNotNullParameter(errorModel, "error");
            this.error = errorModel;
        }

        public final ErrorModel getError() {
            return this.error;
        }
    }
}
