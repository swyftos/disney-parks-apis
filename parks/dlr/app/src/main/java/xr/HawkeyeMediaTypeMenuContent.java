package xr;

import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: xr.b, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\b\u0086\b\u0018\u0000 \"2\u00020\u0001:\u0004#\u000f \fB+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\f\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u000e\u001a\u00020\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001a\u001a\u0004\b\u001b\u0010\u0012R#\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\u001f\u001a\u0004\b \u0010!¨\u0006$"}, d2 = {"Lxr/b;", StringUtils.EMPTY, StringUtils.EMPTY, "guestNameAccessibility", StringUtils.EMPTY, "Lxr/b$b;", "mediaTypes", "Lxr/b$d;", "pin", "<init>", "(Ljava/lang/String;Ljava/util/Map;Lxr/b$d;)V", "guestName", "a", "(Ljava/lang/String;)Ljava/lang/String;", "menuKey", "b", "(Ljava/lang/String;)Lxr/b$b;", "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getGuestNameAccessibility", "Ljava/util/Map;", "getMediaTypes", "()Ljava/util/Map;", "Lxr/b$d;", "c", "()Lxr/b$d;", "Companion", "d", "hawkeye-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class HawkeyeMediaTypeMenuContent {

    @NotNull
    public static final String KEY_MEDIA_LINKED = "LINKED";

    @NotNull
    public static final String KEY_MEDIA_NOT_LINKED = "NOT_LINKED";

    @NotNull
    public static final String KEY_MEDIA_TYPE_ADMISSION_CARD = "ADMISSION_CARD";

    @NotNull
    public static final String KEY_MEDIA_TYPE_MAGIC_BAND = "MAGICBAND";

    @NotNull
    public static final String KEY_MEDIA_TYPE_MAGIC_BAND_PLUS = "MAGICBAND_PLUS";

    @NotNull
    public static final String KEY_MEDIA_TYPE_MEP = "MAIN_ENTRANCE_PASS";

    @NotNull
    public static final String MEDIA_LINKED_COUNT_PLACEHOLDER = "{count}";

    @NotNull
    private final String guestNameAccessibility;

    @NotNull
    private final Map<String, HawkeyeContentMediaType> mediaTypes;

    @NotNull
    private final HawkeyePinContent pin;

    /* JADX INFO: renamed from: xr.b$b, reason: collision with other inner class name and from toString */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u000e\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u0004\u0018\u00010\u00052\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0015\u001a\u00020\u000b2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\u0010R#\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, d2 = {"Lxr/b$b;", StringUtils.EMPTY, StringUtils.EMPTY, "id", StringUtils.EMPTY, "Lxr/b$c;", "states", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "name", "<init>", "(Ljava/lang/String;Ljava/util/Map;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)V", StringUtils.EMPTY, "isLinked", "a", "(Z)Lxr/b$c;", "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getId", "Ljava/util/Map;", "getStates", "()Ljava/util/Map;", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "b", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "hawkeye-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class HawkeyeContentMediaType {

        @NotNull
        private final String id;

        @NotNull
        private final TextWithAccessibility name;

        @NotNull
        private final Map<String, HawkeyeContentMenuMediaState> states;

        public HawkeyeContentMediaType(@NotNull String str, @NotNull Map<String, HawkeyeContentMenuMediaState> map, @NotNull TextWithAccessibility textWithAccessibility) {
            Intrinsics.checkNotNullParameter(str, "id");
            Intrinsics.checkNotNullParameter(map, "states");
            Intrinsics.checkNotNullParameter(textWithAccessibility, "name");
            this.id = str;
            this.states = map;
            this.name = textWithAccessibility;
        }

        @Nullable
        public final HawkeyeContentMenuMediaState a(boolean isLinked) {
            return isLinked ? this.states.get(HawkeyeMediaTypeMenuContent.KEY_MEDIA_LINKED) : this.states.get(HawkeyeMediaTypeMenuContent.KEY_MEDIA_NOT_LINKED);
        }

        @NotNull
        /* JADX INFO: renamed from: b, reason: from getter */
        public final TextWithAccessibility getName() {
            return this.name;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof HawkeyeContentMediaType)) {
                return false;
            }
            HawkeyeContentMediaType hawkeyeContentMediaType = (HawkeyeContentMediaType) other;
            return Intrinsics.areEqual(this.id, hawkeyeContentMediaType.id) && Intrinsics.areEqual(this.states, hawkeyeContentMediaType.states) && Intrinsics.areEqual(this.name, hawkeyeContentMediaType.name);
        }

        public int hashCode() {
            return (((this.id.hashCode() * 31) + this.states.hashCode()) * 31) + this.name.hashCode();
        }

        @NotNull
        public String toString() {
            return "HawkeyeContentMediaType(id=" + this.id + ", states=" + this.states + ", name=" + this.name + ")";
        }
    }

    /* JADX INFO: renamed from: xr.b$c, reason: from toString */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0016\u001a\u0004\b\u0019\u0010\u0018R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Lxr/b$c;", StringUtils.EMPTY, "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "stateDescription", "cta", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "assetId", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/assets/MAAssetType;)V", StringUtils.EMPTY, "mediaCount", "c", "(I)Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", StringUtils.EMPTY, "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getStateDescription", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "b", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "a", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "hawkeye-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class HawkeyeContentMenuMediaState {

        @NotNull
        private final MAAssetType assetId;

        @NotNull
        private final TextWithAccessibility cta;

        @NotNull
        private final TextWithAccessibility stateDescription;

        public HawkeyeContentMenuMediaState(@NotNull TextWithAccessibility textWithAccessibility, @NotNull TextWithAccessibility textWithAccessibility2, @NotNull MAAssetType mAAssetType) {
            Intrinsics.checkNotNullParameter(textWithAccessibility, "stateDescription");
            Intrinsics.checkNotNullParameter(textWithAccessibility2, "cta");
            Intrinsics.checkNotNullParameter(mAAssetType, "assetId");
            this.stateDescription = textWithAccessibility;
            this.cta = textWithAccessibility2;
            this.assetId = mAAssetType;
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public final MAAssetType getAssetId() {
            return this.assetId;
        }

        @NotNull
        /* JADX INFO: renamed from: b, reason: from getter */
        public final TextWithAccessibility getCta() {
            return this.cta;
        }

        @NotNull
        public final TextWithAccessibility c(int mediaCount) {
            return TextWithAccessibility.Companion.toAccessibilityText(StringsKt.replace$default(this.stateDescription.getText(), HawkeyeMediaTypeMenuContent.MEDIA_LINKED_COUNT_PLACEHOLDER, String.valueOf(mediaCount), false, 4, (Object) null), StringsKt.replace$default(this.stateDescription.getAccessibilityText(), HawkeyeMediaTypeMenuContent.MEDIA_LINKED_COUNT_PLACEHOLDER, String.valueOf(mediaCount), false, 4, (Object) null));
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof HawkeyeContentMenuMediaState)) {
                return false;
            }
            HawkeyeContentMenuMediaState hawkeyeContentMenuMediaState = (HawkeyeContentMenuMediaState) other;
            return Intrinsics.areEqual(this.stateDescription, hawkeyeContentMenuMediaState.stateDescription) && Intrinsics.areEqual(this.cta, hawkeyeContentMenuMediaState.cta) && Intrinsics.areEqual(this.assetId, hawkeyeContentMenuMediaState.assetId);
        }

        public int hashCode() {
            return (((this.stateDescription.hashCode() * 31) + this.cta.hashCode()) * 31) + this.assetId.hashCode();
        }

        @NotNull
        public String toString() {
            return "HawkeyeContentMenuMediaState(stateDescription=" + this.stateDescription + ", cta=" + this.cta + ", assetId=" + this.assetId + ")";
        }
    }

    /* JADX INFO: renamed from: xr.b$d, reason: from toString */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0016\u001a\u0004\b\u0019\u0010\u0018R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Lxr/b$d;", StringUtils.EMPTY, StringUtils.EMPTY, "id", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "title", "cta", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "assetId", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/assets/MAAssetType;)V", "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getId", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "c", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "b", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "a", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "hawkeye-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class HawkeyePinContent {

        @NotNull
        private final MAAssetType assetId;

        @NotNull
        private final TextWithAccessibility cta;

        @NotNull
        private final String id;

        @NotNull
        private final TextWithAccessibility title;

        public HawkeyePinContent(@NotNull String str, @NotNull TextWithAccessibility textWithAccessibility, @NotNull TextWithAccessibility textWithAccessibility2, @NotNull MAAssetType mAAssetType) {
            Intrinsics.checkNotNullParameter(str, "id");
            Intrinsics.checkNotNullParameter(textWithAccessibility, "title");
            Intrinsics.checkNotNullParameter(textWithAccessibility2, "cta");
            Intrinsics.checkNotNullParameter(mAAssetType, "assetId");
            this.id = str;
            this.title = textWithAccessibility;
            this.cta = textWithAccessibility2;
            this.assetId = mAAssetType;
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public final MAAssetType getAssetId() {
            return this.assetId;
        }

        @NotNull
        /* JADX INFO: renamed from: b, reason: from getter */
        public final TextWithAccessibility getCta() {
            return this.cta;
        }

        @NotNull
        /* JADX INFO: renamed from: c, reason: from getter */
        public final TextWithAccessibility getTitle() {
            return this.title;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof HawkeyePinContent)) {
                return false;
            }
            HawkeyePinContent hawkeyePinContent = (HawkeyePinContent) other;
            return Intrinsics.areEqual(this.id, hawkeyePinContent.id) && Intrinsics.areEqual(this.title, hawkeyePinContent.title) && Intrinsics.areEqual(this.cta, hawkeyePinContent.cta) && Intrinsics.areEqual(this.assetId, hawkeyePinContent.assetId);
        }

        public int hashCode() {
            return (((((this.id.hashCode() * 31) + this.title.hashCode()) * 31) + this.cta.hashCode()) * 31) + this.assetId.hashCode();
        }

        @NotNull
        public String toString() {
            return "HawkeyePinContent(id=" + this.id + ", title=" + this.title + ", cta=" + this.cta + ", assetId=" + this.assetId + ")";
        }
    }

    public HawkeyeMediaTypeMenuContent(@NotNull String str, @NotNull Map<String, HawkeyeContentMediaType> map, @NotNull HawkeyePinContent hawkeyePinContent) {
        Intrinsics.checkNotNullParameter(str, "guestNameAccessibility");
        Intrinsics.checkNotNullParameter(map, "mediaTypes");
        Intrinsics.checkNotNullParameter(hawkeyePinContent, "pin");
        this.guestNameAccessibility = str;
        this.mediaTypes = map;
        this.pin = hawkeyePinContent;
    }

    @NotNull
    public final String a(@NotNull String guestName) {
        Intrinsics.checkNotNullParameter(guestName, "guestName");
        return StringsKt.replace$default(this.guestNameAccessibility, "{guest}", guestName, false, 4, (Object) null);
    }

    @Nullable
    public final HawkeyeContentMediaType b(@NotNull String menuKey) {
        Intrinsics.checkNotNullParameter(menuKey, "menuKey");
        return this.mediaTypes.get(menuKey);
    }

    @NotNull
    /* JADX INFO: renamed from: c, reason: from getter */
    public final HawkeyePinContent getPin() {
        return this.pin;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HawkeyeMediaTypeMenuContent)) {
            return false;
        }
        HawkeyeMediaTypeMenuContent hawkeyeMediaTypeMenuContent = (HawkeyeMediaTypeMenuContent) other;
        return Intrinsics.areEqual(this.guestNameAccessibility, hawkeyeMediaTypeMenuContent.guestNameAccessibility) && Intrinsics.areEqual(this.mediaTypes, hawkeyeMediaTypeMenuContent.mediaTypes) && Intrinsics.areEqual(this.pin, hawkeyeMediaTypeMenuContent.pin);
    }

    public int hashCode() {
        return (((this.guestNameAccessibility.hashCode() * 31) + this.mediaTypes.hashCode()) * 31) + this.pin.hashCode();
    }

    @NotNull
    public String toString() {
        return "HawkeyeMediaTypeMenuContent(guestNameAccessibility=" + this.guestNameAccessibility + ", mediaTypes=" + this.mediaTypes + ", pin=" + this.pin + ")";
    }
}
