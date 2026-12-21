package com.swmansion.rnscreens.bottomsheet;

import android.content.Context;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.swmansion.rnscreens.ScreenModalFragment;
import com.tagcommander.lib.p000serverside.schemas.TCEventPropertiesNames;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u0000 \f2\u00020\u0001:\u0001\fB\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\n\u001a\u00020\u000bH\u0016R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/swmansion/rnscreens/bottomsheet/BottomSheetDialogScreen;", "Lcom/google/android/material/bottomsheet/BottomSheetDialog;", TCEventPropertiesNames.TCE_CONTEXT, "Landroid/content/Context;", "fragment", "Lcom/swmansion/rnscreens/ScreenModalFragment;", "<init>", "(Landroid/content/Context;Lcom/swmansion/rnscreens/ScreenModalFragment;)V", "fragmentRef", "Ljava/lang/ref/WeakReference;", "cancel", "", "Companion", "react-native-screens_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class BottomSheetDialogScreen extends BottomSheetDialog {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Nullable
    private static final String TAG = Reflection.getOrCreateKotlinClass(BottomSheetDialogScreen.class).getSimpleName();

    @NotNull
    private final WeakReference<ScreenModalFragment> fragmentRef;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BottomSheetDialogScreen(@NotNull Context context, @NotNull ScreenModalFragment screenModalFragment) {
        super(context);
        Intrinsics.checkNotNullParameter(context, TCEventPropertiesNames.TCE_CONTEXT);
        Intrinsics.checkNotNullParameter(screenModalFragment, "fragment");
        this.fragmentRef = new WeakReference<>(screenModalFragment);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.material.bottomsheet.BottomSheetDialog
    public void cancel() {
        ScreenModalFragment screenModalFragment = this.fragmentRef.get();
        Intrinsics.checkNotNull(screenModalFragment);
        screenModalFragment.dismissFromContainer();
        show();
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/swmansion/rnscreens/bottomsheet/BottomSheetDialogScreen$Companion;", "", "<init>", "()V", "TAG", "", "getTAG", "()Ljava/lang/String;", "react-native-screens_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @Nullable
        public final String getTAG() {
            return BottomSheetDialogScreen.TAG;
        }
    }
}
