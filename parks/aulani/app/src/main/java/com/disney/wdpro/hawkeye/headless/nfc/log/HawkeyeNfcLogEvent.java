package com.disney.wdpro.hawkeye.headless.nfc.log;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: HawkeyeNfcLogEvent.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0003\u0004\u0005\u0006B\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\u0004\u0007\b\t\n¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/nfc/log/HawkeyeNfcLogEvent;", "", "()V", "ReaderModeDisabled", "ReaderModeEnabled", "TechDiscovered", "UnsupportedTagTechEncountered", "Lcom/disney/wdpro/hawkeye/headless/nfc/log/HawkeyeNfcLogEvent$ReaderModeEnabled;", "Lcom/disney/wdpro/hawkeye/headless/nfc/log/HawkeyeNfcLogEvent$ReaderModeDisabled;", "Lcom/disney/wdpro/hawkeye/headless/nfc/log/HawkeyeNfcLogEvent$TechDiscovered;", "Lcom/disney/wdpro/hawkeye/headless/nfc/log/HawkeyeNfcLogEvent$UnsupportedTagTechEncountered;", "hawkeye-headless-nfc_release"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public abstract class HawkeyeNfcLogEvent {
    public /* synthetic */ HawkeyeNfcLogEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* JADX INFO: compiled from: HawkeyeNfcLogEvent.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/nfc/log/HawkeyeNfcLogEvent$ReaderModeEnabled;", "Lcom/disney/wdpro/hawkeye/headless/nfc/log/HawkeyeNfcLogEvent;", "()V", "hawkeye-headless-nfc_release"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public static final class ReaderModeEnabled extends HawkeyeNfcLogEvent {
        public static final ReaderModeEnabled INSTANCE = new ReaderModeEnabled();

        private ReaderModeEnabled() {
            super(null);
        }
    }

    private HawkeyeNfcLogEvent() {
    }

    /* JADX INFO: compiled from: HawkeyeNfcLogEvent.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/nfc/log/HawkeyeNfcLogEvent$ReaderModeDisabled;", "Lcom/disney/wdpro/hawkeye/headless/nfc/log/HawkeyeNfcLogEvent;", "()V", "hawkeye-headless-nfc_release"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public static final class ReaderModeDisabled extends HawkeyeNfcLogEvent {
        public static final ReaderModeDisabled INSTANCE = new ReaderModeDisabled();

        private ReaderModeDisabled() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: HawkeyeNfcLogEvent.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0013\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\u0010\u0005J\u000f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\t\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0004HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/nfc/log/HawkeyeNfcLogEvent$TechDiscovered;", "Lcom/disney/wdpro/hawkeye/headless/nfc/log/HawkeyeNfcLogEvent;", "tagTech", "", "", "(Ljava/util/List;)V", "getTagTech", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "hawkeye-headless-nfc_release"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public static final /* data */ class TechDiscovered extends HawkeyeNfcLogEvent {
        private final List<String> tagTech;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ TechDiscovered copy$default(TechDiscovered techDiscovered, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                list = techDiscovered.tagTech;
            }
            return techDiscovered.copy(list);
        }

        public final List<String> component1() {
            return this.tagTech;
        }

        public final TechDiscovered copy(List<String> tagTech) {
            Intrinsics.checkNotNullParameter(tagTech, "tagTech");
            return new TechDiscovered(tagTech);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof TechDiscovered) && Intrinsics.areEqual(this.tagTech, ((TechDiscovered) other).tagTech);
        }

        public int hashCode() {
            return this.tagTech.hashCode();
        }

        public String toString() {
            return "TechDiscovered(tagTech=" + this.tagTech + ')';
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public TechDiscovered(List<String> list) {
            super(null);
            Intrinsics.checkNotNullParameter(list, "tagTech");
            this.tagTech = list;
        }

        public final List<String> getTagTech() {
            return this.tagTech;
        }
    }

    /* JADX INFO: compiled from: HawkeyeNfcLogEvent.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/nfc/log/HawkeyeNfcLogEvent$UnsupportedTagTechEncountered;", "Lcom/disney/wdpro/hawkeye/headless/nfc/log/HawkeyeNfcLogEvent;", "tech", "", "(Ljava/lang/String;)V", "getTech", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "hawkeye-headless-nfc_release"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public static final /* data */ class UnsupportedTagTechEncountered extends HawkeyeNfcLogEvent {
        private final String tech;

        public static /* synthetic */ UnsupportedTagTechEncountered copy$default(UnsupportedTagTechEncountered unsupportedTagTechEncountered, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = unsupportedTagTechEncountered.tech;
            }
            return unsupportedTagTechEncountered.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getTech() {
            return this.tech;
        }

        public final UnsupportedTagTechEncountered copy(String tech) {
            Intrinsics.checkNotNullParameter(tech, "tech");
            return new UnsupportedTagTechEncountered(tech);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof UnsupportedTagTechEncountered) && Intrinsics.areEqual(this.tech, ((UnsupportedTagTechEncountered) other).tech);
        }

        public int hashCode() {
            return this.tech.hashCode();
        }

        public String toString() {
            return "UnsupportedTagTechEncountered(tech=" + this.tech + ')';
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public UnsupportedTagTechEncountered(String str) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "tech");
            this.tech = str;
        }

        public final String getTech() {
            return this.tech;
        }
    }
}
