package com.go.disney.disneycruise.onboard.model.minorpermission;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.common.model.Analytics;
import com.go.disney.disneycruise.common.model.AssemblyButtonModel;
import com.go.disney.disneycruise.common.model.ContentModel;
import com.go.disney.disneycruise.common.model.MediaModel;
import com.go.disney.disneycruise.onboard.analytics.OnBoardMetricsAnalyticsConstants;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PrivacyInterstitialScreen.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0001+BK\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\n0\r¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0006HÆ\u0003J\t\u0010 \u001a\u00020\bHÆ\u0003J\t\u0010!\u001a\u00020\nHÆ\u0003J\t\u0010\"\u001a\u00020\nHÆ\u0003J\u0015\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\n0\rHÆ\u0003J[\u0010$\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\n2\u0014\b\u0002\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\n0\rHÆ\u0001J\u0013\u0010%\u001a\u00020&2\b\u0010'\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010(\u001a\u00020)HÖ\u0001J\t\u0010*\u001a\u00020\u000eHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u000b\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0019R\u001d\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\n0\r¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001c¨\u0006,"}, d2 = {"Lcom/go/disney/disneycruise/onboard/model/minorpermission/PrivacyInterstitialScreen;", "", "content", "Lcom/go/disney/disneycruise/common/model/ContentModel;", "contentAccessibility", OnBoardMetricsAnalyticsConstants.MEDIA, "Lcom/go/disney/disneycruise/common/model/MediaModel;", "footer", "Lcom/go/disney/disneycruise/onboard/model/minorpermission/PrivacyInterstitialScreen$Footer;", "stateAnalytics", "Lcom/go/disney/disneycruise/common/model/Analytics;", "dismissAnalytics", "functionalAnalytics", "", "", "<init>", "(Lcom/go/disney/disneycruise/common/model/ContentModel;Lcom/go/disney/disneycruise/common/model/ContentModel;Lcom/go/disney/disneycruise/common/model/MediaModel;Lcom/go/disney/disneycruise/onboard/model/minorpermission/PrivacyInterstitialScreen$Footer;Lcom/go/disney/disneycruise/common/model/Analytics;Lcom/go/disney/disneycruise/common/model/Analytics;Ljava/util/Map;)V", "getContent", "()Lcom/go/disney/disneycruise/common/model/ContentModel;", "getContentAccessibility", "getMedia", "()Lcom/go/disney/disneycruise/common/model/MediaModel;", "getFooter", "()Lcom/go/disney/disneycruise/onboard/model/minorpermission/PrivacyInterstitialScreen$Footer;", "getStateAnalytics", "()Lcom/go/disney/disneycruise/common/model/Analytics;", "getDismissAnalytics", "getFunctionalAnalytics", "()Ljava/util/Map;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "", "toString", "Footer", "dcl-onboard-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class PrivacyInterstitialScreen {
    private final ContentModel content;
    private final ContentModel contentAccessibility;
    private final Analytics dismissAnalytics;
    private final Footer footer;
    private final Map<String, Analytics> functionalAnalytics;
    private final MediaModel media;
    private final Analytics stateAnalytics;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PrivacyInterstitialScreen copy$default(PrivacyInterstitialScreen privacyInterstitialScreen, ContentModel contentModel, ContentModel contentModel2, MediaModel mediaModel, Footer footer, Analytics analytics, Analytics analytics2, Map map, int i, Object obj) {
        if ((i & 1) != 0) {
            contentModel = privacyInterstitialScreen.content;
        }
        if ((i & 2) != 0) {
            contentModel2 = privacyInterstitialScreen.contentAccessibility;
        }
        if ((i & 4) != 0) {
            mediaModel = privacyInterstitialScreen.media;
        }
        if ((i & 8) != 0) {
            footer = privacyInterstitialScreen.footer;
        }
        if ((i & 16) != 0) {
            analytics = privacyInterstitialScreen.stateAnalytics;
        }
        if ((i & 32) != 0) {
            analytics2 = privacyInterstitialScreen.dismissAnalytics;
        }
        if ((i & 64) != 0) {
            map = privacyInterstitialScreen.functionalAnalytics;
        }
        Analytics analytics3 = analytics2;
        Map map2 = map;
        Analytics analytics4 = analytics;
        MediaModel mediaModel2 = mediaModel;
        return privacyInterstitialScreen.copy(contentModel, contentModel2, mediaModel2, footer, analytics4, analytics3, map2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ContentModel getContent() {
        return this.content;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ContentModel getContentAccessibility() {
        return this.contentAccessibility;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final MediaModel getMedia() {
        return this.media;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Footer getFooter() {
        return this.footer;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Analytics getStateAnalytics() {
        return this.stateAnalytics;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Analytics getDismissAnalytics() {
        return this.dismissAnalytics;
    }

    public final Map<String, Analytics> component7() {
        return this.functionalAnalytics;
    }

    public final PrivacyInterstitialScreen copy(ContentModel content, ContentModel contentAccessibility, MediaModel media, Footer footer, Analytics stateAnalytics, Analytics dismissAnalytics, Map<String, Analytics> functionalAnalytics) {
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(contentAccessibility, "contentAccessibility");
        Intrinsics.checkNotNullParameter(media, OnBoardMetricsAnalyticsConstants.MEDIA);
        Intrinsics.checkNotNullParameter(footer, "footer");
        Intrinsics.checkNotNullParameter(stateAnalytics, "stateAnalytics");
        Intrinsics.checkNotNullParameter(dismissAnalytics, "dismissAnalytics");
        Intrinsics.checkNotNullParameter(functionalAnalytics, "functionalAnalytics");
        return new PrivacyInterstitialScreen(content, contentAccessibility, media, footer, stateAnalytics, dismissAnalytics, functionalAnalytics);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PrivacyInterstitialScreen)) {
            return false;
        }
        PrivacyInterstitialScreen privacyInterstitialScreen = (PrivacyInterstitialScreen) other;
        return Intrinsics.areEqual(this.content, privacyInterstitialScreen.content) && Intrinsics.areEqual(this.contentAccessibility, privacyInterstitialScreen.contentAccessibility) && Intrinsics.areEqual(this.media, privacyInterstitialScreen.media) && Intrinsics.areEqual(this.footer, privacyInterstitialScreen.footer) && Intrinsics.areEqual(this.stateAnalytics, privacyInterstitialScreen.stateAnalytics) && Intrinsics.areEqual(this.dismissAnalytics, privacyInterstitialScreen.dismissAnalytics) && Intrinsics.areEqual(this.functionalAnalytics, privacyInterstitialScreen.functionalAnalytics);
    }

    public int hashCode() {
        return (((((((((((this.content.hashCode() * 31) + this.contentAccessibility.hashCode()) * 31) + this.media.hashCode()) * 31) + this.footer.hashCode()) * 31) + this.stateAnalytics.hashCode()) * 31) + this.dismissAnalytics.hashCode()) * 31) + this.functionalAnalytics.hashCode();
    }

    public String toString() {
        return "PrivacyInterstitialScreen(content=" + this.content + ", contentAccessibility=" + this.contentAccessibility + ", media=" + this.media + ", footer=" + this.footer + ", stateAnalytics=" + this.stateAnalytics + ", dismissAnalytics=" + this.dismissAnalytics + ", functionalAnalytics=" + this.functionalAnalytics + ")";
    }

    public PrivacyInterstitialScreen(ContentModel contentModel, ContentModel contentModel2, MediaModel mediaModel, Footer footer, Analytics analytics, Analytics analytics2, Map<String, Analytics> map) {
        Intrinsics.checkNotNullParameter(contentModel, "content");
        Intrinsics.checkNotNullParameter(contentModel2, "contentAccessibility");
        Intrinsics.checkNotNullParameter(mediaModel, OnBoardMetricsAnalyticsConstants.MEDIA);
        Intrinsics.checkNotNullParameter(footer, "footer");
        Intrinsics.checkNotNullParameter(analytics, "stateAnalytics");
        Intrinsics.checkNotNullParameter(analytics2, "dismissAnalytics");
        Intrinsics.checkNotNullParameter(map, "functionalAnalytics");
        this.content = contentModel;
        this.contentAccessibility = contentModel2;
        this.media = mediaModel;
        this.footer = footer;
        this.stateAnalytics = analytics;
        this.dismissAnalytics = analytics2;
        this.functionalAnalytics = map;
    }

    public final ContentModel getContent() {
        return this.content;
    }

    public final ContentModel getContentAccessibility() {
        return this.contentAccessibility;
    }

    public final MediaModel getMedia() {
        return this.media;
    }

    public final Footer getFooter() {
        return this.footer;
    }

    public final Analytics getStateAnalytics() {
        return this.stateAnalytics;
    }

    public final Analytics getDismissAnalytics() {
        return this.dismissAnalytics;
    }

    public final Map<String, Analytics> getFunctionalAnalytics() {
        return this.functionalAnalytics;
    }

    /* JADX INFO: compiled from: PrivacyInterstitialScreen.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u0015\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003J3\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u001d\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0019"}, d2 = {"Lcom/go/disney/disneycruise/onboard/model/minorpermission/PrivacyInterstitialScreen$Footer;", "", "notes", "", "notesAccessibility", "ctas", "", "Lcom/go/disney/disneycruise/common/model/AssemblyButtonModel;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", "getNotes", "()Ljava/lang/String;", "getNotesAccessibility", "getCtas", "()Ljava/util/Map;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "dcl-onboard-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final /* data */ class Footer {
        private final Map<String, AssemblyButtonModel> ctas;
        private final String notes;
        private final String notesAccessibility;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Footer copy$default(Footer footer, String str, String str2, Map map, int i, Object obj) {
            if ((i & 1) != 0) {
                str = footer.notes;
            }
            if ((i & 2) != 0) {
                str2 = footer.notesAccessibility;
            }
            if ((i & 4) != 0) {
                map = footer.ctas;
            }
            return footer.copy(str, str2, map);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getNotes() {
            return this.notes;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getNotesAccessibility() {
            return this.notesAccessibility;
        }

        public final Map<String, AssemblyButtonModel> component3() {
            return this.ctas;
        }

        public final Footer copy(String notes, String notesAccessibility, Map<String, AssemblyButtonModel> ctas) {
            Intrinsics.checkNotNullParameter(notes, "notes");
            Intrinsics.checkNotNullParameter(notesAccessibility, "notesAccessibility");
            Intrinsics.checkNotNullParameter(ctas, "ctas");
            return new Footer(notes, notesAccessibility, ctas);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Footer)) {
                return false;
            }
            Footer footer = (Footer) other;
            return Intrinsics.areEqual(this.notes, footer.notes) && Intrinsics.areEqual(this.notesAccessibility, footer.notesAccessibility) && Intrinsics.areEqual(this.ctas, footer.ctas);
        }

        public int hashCode() {
            return (((this.notes.hashCode() * 31) + this.notesAccessibility.hashCode()) * 31) + this.ctas.hashCode();
        }

        public String toString() {
            return "Footer(notes=" + this.notes + ", notesAccessibility=" + this.notesAccessibility + ", ctas=" + this.ctas + ")";
        }

        public Footer(String str, String str2, Map<String, AssemblyButtonModel> map) {
            Intrinsics.checkNotNullParameter(str, "notes");
            Intrinsics.checkNotNullParameter(str2, "notesAccessibility");
            Intrinsics.checkNotNullParameter(map, "ctas");
            this.notes = str;
            this.notesAccessibility = str2;
            this.ctas = map;
        }

        public final String getNotes() {
            return this.notes;
        }

        public final String getNotesAccessibility() {
            return this.notesAccessibility;
        }

        public final Map<String, AssemblyButtonModel> getCtas() {
            return this.ctas;
        }
    }
}
