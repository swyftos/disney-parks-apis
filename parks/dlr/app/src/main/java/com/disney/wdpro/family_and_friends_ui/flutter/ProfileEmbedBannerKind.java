package com.disney.wdpro.family_and_friends_ui.flutter;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u0000 \u000e2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000eB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/flutter/ProfileEmbedBannerKind;", "", "raw", "", "<init>", "(Ljava/lang/String;II)V", "getRaw", "()I", "NONE", "PROFILE_CREATED", "INVITE_SENT", "GUEST_HUB_QR_LINK_SUCCESS", "QR_SCAN_RESULT_INVALID_CODE", "QR_SCAN_RESULT_LINK_SUCCESS", "Companion", "family-and-friends-flutter_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public enum ProfileEmbedBannerKind {
    NONE(0),
    PROFILE_CREATED(1),
    INVITE_SENT(2),
    GUEST_HUB_QR_LINK_SUCCESS(3),
    QR_SCAN_RESULT_INVALID_CODE(4),
    QR_SCAN_RESULT_LINK_SUCCESS(5);

    private final int raw;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/flutter/ProfileEmbedBannerKind$Companion;", "", "<init>", "()V", "ofRaw", "Lcom/disney/wdpro/family_and_friends_ui/flutter/ProfileEmbedBannerKind;", "raw", "", "family-and-friends-flutter_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nProfileEmbedApi.g.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ProfileEmbedApi.g.kt\ncom/disney/wdpro/family_and_friends_ui/flutter/ProfileEmbedBannerKind$Companion\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,522:1\n1400#2,2:523\n*S KotlinDebug\n*F\n+ 1 ProfileEmbedApi.g.kt\ncom/disney/wdpro/family_and_friends_ui/flutter/ProfileEmbedBannerKind$Companion\n*L\n116#1:523,2\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @Nullable
        public final ProfileEmbedBannerKind ofRaw(int raw) {
            for (ProfileEmbedBannerKind profileEmbedBannerKind : ProfileEmbedBannerKind.values()) {
                if (profileEmbedBannerKind.getRaw() == raw) {
                    return profileEmbedBannerKind;
                }
            }
            return null;
        }

        private Companion() {
        }
    }

    ProfileEmbedBannerKind(int i) {
        this.raw = i;
    }

    @NotNull
    public static EnumEntries<ProfileEmbedBannerKind> getEntries() {
        return $ENTRIES;
    }

    public final int getRaw() {
        return this.raw;
    }
}
