package com.disney.wdpro.ma.orion.ui.common.ui.loader;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.disney.wdpro.analytics.t;
import com.disney.wdpro.ma.orion.ui.R;
import com.disney.wdpro.ma.orion.ui.common.models.OrionFullScreenLoaderConfig;
import com.disney.wdpro.ma.orion.ui.pam.MagicAccessFlutterConstants;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.opp.dine.data.services.order.OppErrorCodes;
import com.disney.wdpro.support.radial_spinner.VistaRadialLoader;
import com.disney.wdpro.support.radial_spinner.f;
import com.disney.wdpro.support.radial_spinner.g;
import com.disney.wdpro.support.radial_spinner.h;
import com.disney.wdpro.support.radial_spinner.i;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import m4.d;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 >2\u00020\u0001:\u0001>B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ#\u0010\u0012\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\n2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J5\u0010\u001d\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\u00162\b\u0010\u0018\u001a\u0004\u0018\u00010\u00162\b\b\u0002\u0010\u001a\u001a\u00020\u00192\b\b\u0002\u0010\u001c\u001a\u00020\u001bH\u0007¢\u0006\u0004\b\u001d\u0010\u001eJ=\u0010\"\u001a\u00020\f2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u00102\b\b\u0002\u0010!\u001a\u00020 H\u0007¢\u0006\u0004\b\"\u0010#J\u0015\u0010\"\u001a\u00020\f2\u0006\u0010%\u001a\u00020$¢\u0006\u0004\b\"\u0010&J\u0019\u0010(\u001a\u00020\f2\b\b\u0002\u0010'\u001a\u00020 H\u0007¢\u0006\u0004\b(\u0010)J\r\u0010*\u001a\u00020 ¢\u0006\u0004\b*\u0010+J\u000f\u0010,\u001a\u00020\fH\u0014¢\u0006\u0004\b,\u0010\u0015R\u0014\u0010.\u001a\u00020-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u0014\u00101\u001a\u0002008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R\u0018\u00104\u001a\u0004\u0018\u0001038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00105R\u0018\u00107\u001a\u0004\u0018\u0001068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00108R\u0018\u0010:\u001a\u0004\u0018\u0001098\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010;R\u0016\u0010<\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010=¨\u0006?"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/common/ui/loader/OrionVistaLoaderOverlay;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "message", "", "applyLabel", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)V", "elapsedMessage", "", "thresholdSeconds", "scheduleElapsedMessage", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ljava/lang/Long;)V", "cancelPending", "()V", "", "tag", "className", "Lcom/disney/wdpro/analytics/t$b;", "spinnerType", "Lcom/disney/wdpro/support/radial_spinner/h;", "size", "configure", "(Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/analytics/t$b;Lcom/disney/wdpro/support/radial_spinner/h;)V", "elapsedThresholdSeconds", "", "translucent", "show", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ljava/lang/Long;Z)V", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFullScreenLoaderConfig;", "config", "(Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFullScreenLoaderConfig;)V", "animate", MagicAccessFlutterConstants.METHOD_DISMISS, "(Z)V", "isShowing", "()Z", "onDetachedFromWindow", "Lcom/disney/wdpro/support/radial_spinner/VistaRadialLoader;", "spinner", "Lcom/disney/wdpro/support/radial_spinner/VistaRadialLoader;", "Landroid/widget/TextView;", "label", "Landroid/widget/TextView;", "Landroid/view/ViewPropertyAnimator;", "fadeAnimation", "Landroid/view/ViewPropertyAnimator;", "Ljava/lang/Runnable;", "elapsedMessageRunnable", "Ljava/lang/Runnable;", "Lcom/disney/wdpro/support/radial_spinner/a;", "reportModel", "Lcom/disney/wdpro/support/radial_spinner/a;", "loaderSize", "Lcom/disney/wdpro/support/radial_spinner/h;", "Companion", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionVistaLoaderOverlay.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionVistaLoaderOverlay.kt\ncom/disney/wdpro/ma/orion/ui/common/ui/loader/OrionVistaLoaderOverlay\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,280:1\n1#2:281\n*E\n"})
public final class OrionVistaLoaderOverlay extends FrameLayout {
    private static final long FADE_DURATION_MS = 500;
    private static final long FADE_START_DELAY_MS = 200;
    private static final long MILLIS_PER_SECOND = 1000;
    private static final int TRANSLUCENT_ALPHA = 204;

    @Nullable
    private Runnable elapsedMessageRunnable;

    @Nullable
    private ViewPropertyAnimator fadeAnimation;

    @NotNull
    private final TextView label;

    @NotNull
    private h loaderSize;

    @Nullable
    private com.disney.wdpro.support.radial_spinner.a reportModel;

    @NotNull
    private final VistaRadialLoader spinner;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J=\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0013\u001a\u00020\u00108\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0013\u0010\u0012R\u0014\u0010\u0014\u001a\u00020\u00108\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0014\u0010\u0012R\u0014\u0010\u0016\u001a\u00020\u00158\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/common/ui/loader/OrionVistaLoaderOverlay$Companion;", "", "<init>", "()V", "Landroid/view/ViewGroup;", "root", "", "tag", "className", "Lcom/disney/wdpro/analytics/t$b;", "spinnerType", "Lcom/disney/wdpro/support/radial_spinner/h;", "size", "Lcom/disney/wdpro/ma/orion/ui/common/ui/loader/OrionVistaLoaderOverlay;", "attachTo", "(Landroid/view/ViewGroup;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/analytics/t$b;Lcom/disney/wdpro/support/radial_spinner/h;)Lcom/disney/wdpro/ma/orion/ui/common/ui/loader/OrionVistaLoaderOverlay;", "", "FADE_START_DELAY_MS", "J", "FADE_DURATION_MS", "MILLIS_PER_SECOND", "", "TRANSLUCENT_ALPHA", "I", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ OrionVistaLoaderOverlay attachTo$default(Companion companion, ViewGroup viewGroup, String str, String str2, t.b bVar, h hVar, int i, Object obj) {
            if ((i & 8) != 0) {
                bVar = t.b.FULL;
            }
            t.b bVar2 = bVar;
            if ((i & 16) != 0) {
                hVar = h.MEDIUM;
            }
            return companion.attachTo(viewGroup, str, str2, bVar2, hVar);
        }

        @JvmStatic
        @JvmOverloads
        @NotNull
        public final OrionVistaLoaderOverlay attachTo(@NotNull ViewGroup viewGroup, @NotNull String str, @Nullable String str2) {
            Intrinsics.checkNotNullParameter(viewGroup, "root");
            Intrinsics.checkNotNullParameter(str, "tag");
            return attachTo$default(this, viewGroup, str, str2, null, null, 24, null);
        }

        private Companion() {
        }

        @JvmStatic
        @JvmOverloads
        @NotNull
        public final OrionVistaLoaderOverlay attachTo(@NotNull ViewGroup viewGroup, @NotNull String str, @Nullable String str2, @NotNull t.b bVar) {
            Intrinsics.checkNotNullParameter(viewGroup, "root");
            Intrinsics.checkNotNullParameter(str, "tag");
            Intrinsics.checkNotNullParameter(bVar, "spinnerType");
            return attachTo$default(this, viewGroup, str, str2, bVar, null, 16, null);
        }

        @JvmStatic
        @JvmOverloads
        @NotNull
        public final OrionVistaLoaderOverlay attachTo(@NotNull ViewGroup root, @NotNull String tag, @Nullable String className, @NotNull t.b spinnerType, @NotNull h size) {
            Intrinsics.checkNotNullParameter(root, "root");
            Intrinsics.checkNotNullParameter(tag, "tag");
            Intrinsics.checkNotNullParameter(spinnerType, "spinnerType");
            Intrinsics.checkNotNullParameter(size, "size");
            Context context = root.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            OrionVistaLoaderOverlay orionVistaLoaderOverlay = new OrionVistaLoaderOverlay(context, null, 0, 6, null);
            orionVistaLoaderOverlay.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
            orionVistaLoaderOverlay.setVisibility(8);
            orionVistaLoaderOverlay.configure(tag, className, spinnerType, size);
            root.addView(orionVistaLoaderOverlay);
            return orionVistaLoaderOverlay;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public OrionVistaLoaderOverlay(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void applyLabel(TextWithAccessibility message) {
        if (message == null) {
            this.label.setText((CharSequence) null);
            this.label.setVisibility(8);
        } else {
            this.label.setText(message.getText());
            this.label.setContentDescription(message.getAccessibilityText());
            this.label.setVisibility(0);
        }
    }

    @JvmStatic
    @JvmOverloads
    @NotNull
    public static final OrionVistaLoaderOverlay attachTo(@NotNull ViewGroup viewGroup, @NotNull String str, @Nullable String str2) {
        return INSTANCE.attachTo(viewGroup, str, str2);
    }

    private final void cancelPending() {
        ViewPropertyAnimator viewPropertyAnimator = this.fadeAnimation;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
        this.fadeAnimation = null;
        Runnable runnable = this.elapsedMessageRunnable;
        if (runnable != null) {
            removeCallbacks(runnable);
        }
        this.elapsedMessageRunnable = null;
    }

    public static /* synthetic */ void configure$default(OrionVistaLoaderOverlay orionVistaLoaderOverlay, String str, String str2, t.b bVar, h hVar, int i, Object obj) {
        if ((i & 4) != 0) {
            bVar = t.b.FULL;
        }
        if ((i & 8) != 0) {
            hVar = h.MEDIUM;
        }
        orionVistaLoaderOverlay.configure(str, str2, bVar, hVar);
    }

    public static /* synthetic */ void dismiss$default(OrionVistaLoaderOverlay orionVistaLoaderOverlay, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        orionVistaLoaderOverlay.dismiss(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void dismiss$lambda$0(OrionVistaLoaderOverlay orionVistaLoaderOverlay) {
        orionVistaLoaderOverlay.spinner.stop();
        orionVistaLoaderOverlay.setVisibility(8);
    }

    private final void scheduleElapsedMessage(final TextWithAccessibility elapsedMessage, Long thresholdSeconds) {
        if (elapsedMessage == null || thresholdSeconds == null) {
            return;
        }
        Runnable runnable = new Runnable() { // from class: com.disney.wdpro.ma.orion.ui.common.ui.loader.a
            @Override // java.lang.Runnable
            public final void run() {
                this.a.applyLabel(elapsedMessage);
            }
        };
        this.elapsedMessageRunnable = runnable;
        postDelayed(runnable, thresholdSeconds.longValue() * 1000);
    }

    public static /* synthetic */ void show$default(OrionVistaLoaderOverlay orionVistaLoaderOverlay, TextWithAccessibility textWithAccessibility, TextWithAccessibility textWithAccessibility2, Long l, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            textWithAccessibility = null;
        }
        if ((i & 2) != 0) {
            textWithAccessibility2 = null;
        }
        if ((i & 4) != 0) {
            l = null;
        }
        if ((i & 8) != 0) {
            z = false;
        }
        orionVistaLoaderOverlay.show(textWithAccessibility, textWithAccessibility2, l, z);
    }

    @JvmOverloads
    public final void configure(@NotNull String str, @Nullable String str2) {
        Intrinsics.checkNotNullParameter(str, "tag");
        configure$default(this, str, str2, null, null, 12, null);
    }

    @JvmOverloads
    public final void dismiss() {
        dismiss$default(this, false, 1, null);
    }

    public final boolean isShowing() {
        return getVisibility() == 0;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        cancelPending();
        this.spinner.stop();
        super.onDetachedFromWindow();
    }

    @JvmOverloads
    public final void show() {
        show$default(this, null, null, null, false, 15, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public OrionVistaLoaderOverlay(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @JvmStatic
    @JvmOverloads
    @NotNull
    public static final OrionVistaLoaderOverlay attachTo(@NotNull ViewGroup viewGroup, @NotNull String str, @Nullable String str2, @NotNull t.b bVar) {
        return INSTANCE.attachTo(viewGroup, str, str2, bVar);
    }

    @JvmOverloads
    public final void configure(@NotNull String str, @Nullable String str2, @NotNull t.b bVar) {
        Intrinsics.checkNotNullParameter(str, "tag");
        Intrinsics.checkNotNullParameter(bVar, "spinnerType");
        configure$default(this, str, str2, bVar, null, 8, null);
    }

    @JvmOverloads
    public final void dismiss(boolean animate) {
        cancelPending();
        if (getVisibility() == 8) {
            return;
        }
        if (!animate) {
            this.spinner.stop();
            setVisibility(8);
            return;
        }
        ViewPropertyAnimator viewPropertyAnimatorWithEndAction = animate().alpha(0.0f).setStartDelay(FADE_START_DELAY_MS).setDuration(FADE_DURATION_MS).withEndAction(new Runnable() { // from class: com.disney.wdpro.ma.orion.ui.common.ui.loader.b
            @Override // java.lang.Runnable
            public final void run() {
                OrionVistaLoaderOverlay.dismiss$lambda$0(this.a);
            }
        });
        this.fadeAnimation = viewPropertyAnimatorWithEndAction;
        if (viewPropertyAnimatorWithEndAction != null) {
            viewPropertyAnimatorWithEndAction.start();
        }
    }

    @JvmOverloads
    public final void show(@Nullable TextWithAccessibility textWithAccessibility) {
        show$default(this, textWithAccessibility, null, null, false, 14, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public OrionVistaLoaderOverlay(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.loaderSize = h.MEDIUM;
        LayoutInflater.from(context).inflate(R.layout.orion_vista_loader_overlay, (ViewGroup) this, true);
        VistaRadialLoader vistaRadialLoaderFindViewById = findViewById(R.id.orionLoaderSpinner);
        Intrinsics.checkNotNullExpressionValue(vistaRadialLoaderFindViewById, "findViewById(...)");
        this.spinner = vistaRadialLoaderFindViewById;
        View viewFindViewById = findViewById(R.id.orionLoaderLabel);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.label = (TextView) viewFindViewById;
        setClickable(true);
        setFocusable(false);
        setBackgroundColor(androidx.core.content.a.getColor(context, R.color.white));
        if (getVisibility() != 0) {
            setVisibility(8);
        }
    }

    @JvmStatic
    @JvmOverloads
    @NotNull
    public static final OrionVistaLoaderOverlay attachTo(@NotNull ViewGroup viewGroup, @NotNull String str, @Nullable String str2, @NotNull t.b bVar, @NotNull h hVar) {
        return INSTANCE.attachTo(viewGroup, str, str2, bVar, hVar);
    }

    @JvmOverloads
    public final void configure(@NotNull String tag, @Nullable String className, @NotNull t.b spinnerType, @NotNull h size) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(spinnerType, "spinnerType");
        Intrinsics.checkNotNullParameter(size, "size");
        this.loaderSize = size;
        this.reportModel = new com.disney.wdpro.support.radial_spinner.a(tag, className, t.c.MA, spinnerType, (Map) null, 16, (DefaultConstructorMarker) null);
    }

    @JvmOverloads
    public final void show(@Nullable TextWithAccessibility textWithAccessibility, @Nullable TextWithAccessibility textWithAccessibility2) {
        show$default(this, textWithAccessibility, textWithAccessibility2, null, false, 12, null);
    }

    @JvmOverloads
    public final void show(@Nullable TextWithAccessibility textWithAccessibility, @Nullable TextWithAccessibility textWithAccessibility2, @Nullable Long l) {
        show$default(this, textWithAccessibility, textWithAccessibility2, l, false, 8, null);
    }

    @JvmOverloads
    public final void show(@Nullable TextWithAccessibility message, @Nullable TextWithAccessibility elapsedMessage, @Nullable Long elapsedThresholdSeconds, boolean translucent) {
        cancelPending();
        int color = androidx.core.content.a.getColor(getContext(), R.color.white);
        if (translucent) {
            color = d.l(color, 204);
        }
        setBackgroundColor(color);
        applyLabel(message);
        if (isShowing()) {
            scheduleElapsedMessage(elapsedMessage, elapsedThresholdSeconds);
            return;
        }
        this.spinner.stop();
        this.spinner.i(new g((String) null, (i) null, this.loaderSize, (f) null, com.disney.wdpro.support.radial_spinner.d.LOTTIE, (Function0) null, (Function0) null, OppErrorCodes.SERVICES_ERROR_RETRYABLE, (DefaultConstructorMarker) null), this.reportModel);
        setAlpha(1.0f);
        setVisibility(0);
        this.spinner.u();
        scheduleElapsedMessage(elapsedMessage, elapsedThresholdSeconds);
    }

    public /* synthetic */ OrionVistaLoaderOverlay(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    public final void show(@NotNull OrionFullScreenLoaderConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        show(new TextWithAccessibility(config.getMessage(), (String) null, 2, (DefaultConstructorMarker) null), config.getElapsedLoadingMessage(), config.getElapsedLoadingMessageThresholdInSeconds(), config.isTranslucent());
    }
}
