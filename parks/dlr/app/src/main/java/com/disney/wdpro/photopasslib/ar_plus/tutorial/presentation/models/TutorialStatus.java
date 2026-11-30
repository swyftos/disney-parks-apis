package com.disney.wdpro.photopasslib.ar_plus.tutorial.presentation.models;

import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\tB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/photopasslib/ar_plus/tutorial/presentation/models/TutorialStatus;", "", "<init>", "(Ljava/lang/String;I)V", "TOGGLE_FLASH", "HELP", "CAMERA", "LENSES", "EXPLORE", "Companion", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public enum TutorialStatus {
    TOGGLE_FLASH,
    HELP,
    CAMERA,
    LENSES,
    EXPLORE;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005J\u000e\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/photopasslib/ar_plus/tutorial/presentation/models/TutorialStatus$Companion;", "", "<init>", "()V", "next", "Lcom/disney/wdpro/photopasslib/ar_plus/tutorial/presentation/models/TutorialStatus;", "tutorialStatus", "preview", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[TutorialStatus.values().length];
                try {
                    iArr[TutorialStatus.TOGGLE_FLASH.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[TutorialStatus.HELP.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[TutorialStatus.CAMERA.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[TutorialStatus.LENSES.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[TutorialStatus.EXPLORE.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        @NotNull
        public final TutorialStatus next(@NotNull TutorialStatus tutorialStatus) throws NoWhenBranchMatchedException {
            Intrinsics.checkNotNullParameter(tutorialStatus, "tutorialStatus");
            int i = WhenMappings.$EnumSwitchMapping$0[tutorialStatus.ordinal()];
            if (i == 1) {
                return TutorialStatus.HELP;
            }
            if (i == 2) {
                return TutorialStatus.CAMERA;
            }
            if (i == 3) {
                return TutorialStatus.LENSES;
            }
            if (i == 4) {
                return TutorialStatus.EXPLORE;
            }
            if (i == 5) {
                return TutorialStatus.TOGGLE_FLASH;
            }
            throw new NoWhenBranchMatchedException();
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        @NotNull
        public final TutorialStatus preview(@NotNull TutorialStatus tutorialStatus) throws NoWhenBranchMatchedException {
            Intrinsics.checkNotNullParameter(tutorialStatus, "tutorialStatus");
            int i = WhenMappings.$EnumSwitchMapping$0[tutorialStatus.ordinal()];
            if (i == 1) {
                return TutorialStatus.EXPLORE;
            }
            if (i == 2) {
                return TutorialStatus.TOGGLE_FLASH;
            }
            if (i == 3) {
                return TutorialStatus.HELP;
            }
            if (i == 4) {
                return TutorialStatus.CAMERA;
            }
            if (i == 5) {
                return TutorialStatus.LENSES;
            }
            throw new NoWhenBranchMatchedException();
        }

        private Companion() {
        }
    }

    @NotNull
    public static EnumEntries<TutorialStatus> getEntries() {
        return $ENTRIES;
    }
}
