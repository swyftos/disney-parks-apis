package com.disney.wdpro.family_and_friends_ui.ui.view;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.Window;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.disney.wdpro.family_and_friends_ui.R;
import com.disney.wdpro.family_and_friends_ui.util.ProfileGlueTextUtilsKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001:\u0001\u0019B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tB\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\nB\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\b\u0010\rB#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\u000eJ\u0019\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0014¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0014R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0015R\u0014\u0010\u0018\u001a\u00020\u000b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/ui/view/AlphaLoader;", "Landroidx/appcompat/app/c;", "Landroid/content/Context;", "context", "", "loaderMsg", "Lcom/disney/wdpro/family_and_friends_ui/ui/view/AlphaLoader$Alignment;", "alignment", "<init>", "(Landroid/content/Context;Ljava/lang/String;Lcom/disney/wdpro/family_and_friends_ui/ui/view/AlphaLoader$Alignment;)V", "(Landroid/content/Context;Ljava/lang/String;)V", "", "loaderMsgResId", "(Landroid/content/Context;I)V", "(Landroid/content/Context;ILcom/disney/wdpro/family_and_friends_ui/ui/view/AlphaLoader$Alignment;)V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "Ljava/lang/String;", "Lcom/disney/wdpro/family_and_friends_ui/ui/view/AlphaLoader$Alignment;", "getAlignmentRule", "()I", "alignmentRule", "Alignment", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class AlphaLoader extends androidx.appcompat.app.c {

    @NotNull
    private final Alignment alignment;

    @NotNull
    private final String loaderMsg;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/ui/view/AlphaLoader$Alignment;", "", "<init>", "(Ljava/lang/String;I)V", "TOP", "CENTERED", "BOTTOM", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum Alignment {
        TOP,
        CENTERED,
        BOTTOM;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<Alignment> getEntries() {
            return $ENTRIES;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Alignment.values().length];
            try {
                iArr[Alignment.TOP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Alignment.BOTTOM.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Alignment.CENTERED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AlphaLoader(@NotNull Context context, @NotNull String str, @NotNull Alignment alignment) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "loaderMsg");
        Intrinsics.checkNotNullParameter(alignment, "alignment");
        this.loaderMsg = str;
        this.alignment = alignment;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final int getAlignmentRule() throws NoWhenBranchMatchedException {
        int i = WhenMappings.$EnumSwitchMapping$0[this.alignment.ordinal()];
        if (i == 1) {
            return 10;
        }
        if (i == 2) {
            return 12;
        }
        if (i == 3) {
            return 13;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Window window = getWindow();
        Intrinsics.checkNotNull(window);
        window.setBackgroundDrawable(new ColorDrawable(0));
        Window window2 = getWindow();
        Intrinsics.checkNotNull(window2);
        window2.setLayout(-1, -1);
        Window window3 = getWindow();
        Intrinsics.checkNotNull(window3);
        window3.clearFlags(2);
        setCancelable(false);
        setCanceledOnTouchOutside(false);
        setContentView(R.layout.view_alpha_loader);
        TextView textView = (TextView) findViewById(R.id.tv_footer_loader_msg);
        if (textView != null) {
            textView.setText(this.loaderMsg);
        }
        LinearLayout linearLayout = (LinearLayout) findViewById(R.id.container_alpha_loader);
        if (linearLayout != null) {
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
            layoutParams.addRule(getAlignmentRule());
            linearLayout.setLayoutParams(layoutParams);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AlphaLoader(@NotNull Context context, @NotNull String str) {
        this(context, str, Alignment.CENTERED);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "loaderMsg");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AlphaLoader(@NotNull Context context, int i) {
        this(context, ProfileGlueTextUtilsKt.resolveGlueTextFromRes(context, i, new String[0]), Alignment.CENTERED);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AlphaLoader(@NotNull Context context, int i, @NotNull Alignment alignment) {
        this(context, ProfileGlueTextUtilsKt.resolveGlueTextFromRes(context, i, new String[0]), alignment);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(alignment, "alignment");
    }
}
