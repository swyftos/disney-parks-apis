package jp.tokyodisneyresort.portalapp.ui.details;

import U7.C1908E0;
import U7.C1917c;
import U7.C1952v;
import U7.P0;
import U7.d1;
import U7.q1;
import U7.r1;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.text.Spanned;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.domain.data.AttractionConditionOperatingV5;
import jp.tokyodisneyresort.portalapp.domain.data.AttractionEffect;
import jp.tokyodisneyresort.portalapp.domain.data.AttractionV2;
import jp.tokyodisneyresort.portalapp.domain.data.Restriction;
import jp.tokyodisneyresort.portalapp.ui.common.AllNightDayOperationTimeLayoutView;
import jp.tokyodisneyresort.portalapp.ui.common.OperationTimeLayoutView;
import jp.tokyodisneyresort.portalapp.ui.user.NotificationSettingsActivity;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1346t;
import x7.f1;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.details.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AttractionDetailView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000m\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\b\u0005*\u00011\u0018\u00002\u00020\u00012\u00020\u0002B'\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nB\u001b\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\t\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J/\u0010\u001c\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\r\u0010\u001e\u001a\u00020\u000e¢\u0006\u0004\b\u001e\u0010\u0010J\r\u0010\u001f\u001a\u00020\u000e¢\u0006\u0004\b\u001f\u0010\u0010R\u0016\u0010#\u001a\u00020 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R\u0016\u0010'\u001a\u00020$8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b%\u0010&R\u0016\u0010\f\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010\u001eR$\u00100\u001a\u0004\u0018\u00010)8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\u0014\u00104\u001a\u0002018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103¨\u00065"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/details/c;", "Ljp/tokyodisneyresort/portalapp/ui/details/u;", "LL8/e0;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "isSnapPhoto", "(Landroid/content/Context;Z)V", "Lza/G;", "a0", "()V", "Ljp/tokyodisneyresort/portalapp/domain/data/AttractionConditionOperatingV5;", "operating", "Landroid/view/View;", "W", "(Ljp/tokyodisneyresort/portalapp/domain/data/AttractionConditionOperatingV5;)Landroid/view/View;", "LP7/a;", "facilityInfo", "isLoggedIn", "isInPark", "Lg8/a;", "openState", "u", "(LP7/a;ZZLg8/a;)V", "Z", "Y", "Lx7/f1;", "z", "Lx7/f1;", "binding", "Ljp/tokyodisneyresort/portalapp/domain/data/AttractionV2;", "A", "Ljp/tokyodisneyresort/portalapp/domain/data/AttractionV2;", "attraction", "B", "Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/b;", "C", "Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/b;", "getCategoryType", "()Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/b;", "setCategoryType", "(Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/b;)V", "categoryType", "jp/tokyodisneyresort/portalapp/ui/details/c$g", "D", "Ljp/tokyodisneyresort/portalapp/ui/details/c$g;", "settingsReceiver", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class C1100c extends AbstractC1127u implements L8.e0 {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private AttractionV2 attraction;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private boolean isSnapPhoto;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    private jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b categoryType;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    private final g settingsReceiver;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    private f1 binding;

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.details.c$a */
    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class a<T> implements Comparator {
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return Ba.a.d(Long.valueOf(((AttractionEffect) t).N9()), Long.valueOf(((AttractionEffect) t2).N9()));
        }
    }

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.details.c$b */
    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class b<T> implements Comparator {
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return Ba.a.d(Long.valueOf(((Restriction) t).N9()), Long.valueOf(((Restriction) t2).N9()));
        }
    }

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.details.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/a0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class ViewOnClickListenerC0098c implements View.OnClickListener {
        final /* synthetic */ View a;
        final /* synthetic */ C1100c b;

        /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.details.c$c$a */
        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
        public static final class a implements Ka.l<Long, p079za.G> {
            final /* synthetic */ View a;
            final /* synthetic */ ViewOnClickListenerC0098c b;

            public a(View view, ViewOnClickListenerC0098c viewOnClickListenerC0098c) {
                this.a = view;
                this.b = viewOnClickListenerC0098c;
            }

            public final void a(Long l) {
                this.a.setOnClickListener(this.b);
            }

            @Override // Ka.l
            public /* bridge */ /* synthetic */ p079za.G invoke(Long l) {
                a(l);
                return p079za.G.a;
            }
        }

        public ViewOnClickListenerC0098c(View view, C1100c c1100c) {
            this.a = view;
            this.b = c1100c;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            this.a.setOnClickListener(null);
            Tb.c.y(q1.o(this.a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new jp.tokyodisneyresort.portalapp.utils.Z(new a(this.a, this)));
            this.b.getOnMapButtonClickListener().invoke();
        }
    }

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.details.c$d */
    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/a0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class d implements View.OnClickListener {
        final /* synthetic */ View a;
        final /* synthetic */ C1100c b;

        /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.details.c$d$a */
        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
        public static final class a implements Ka.l<Long, p079za.G> {
            final /* synthetic */ View a;
            final /* synthetic */ d b;

            public a(View view, d dVar) {
                this.a = view;
                this.b = dVar;
            }

            public final void a(Long l) {
                this.a.setOnClickListener(this.b);
            }

            @Override // Ka.l
            public /* bridge */ /* synthetic */ p079za.G invoke(Long l) {
                a(l);
                return p079za.G.a;
            }
        }

        public d(View view, C1100c c1100c) {
            this.a = view;
            this.b = c1100c;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            this.a.setOnClickListener(null);
            Tb.c.y(q1.o(this.a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new jp.tokyodisneyresort.portalapp.utils.Z(new a(this.a, this)));
            this.b.getStandbyPassClickListener().invoke(this.b);
        }
    }

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.details.c$e */
    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/a0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class e implements View.OnClickListener {
        final /* synthetic */ View a;
        final /* synthetic */ C1100c b;

        /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.details.c$e$a */
        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
        public static final class a implements Ka.l<Long, p079za.G> {
            final /* synthetic */ View a;
            final /* synthetic */ e b;

            public a(View view, e eVar) {
                this.a = view;
                this.b = eVar;
            }

            public final void a(Long l) {
                this.a.setOnClickListener(this.b);
            }

            @Override // Ka.l
            public /* bridge */ /* synthetic */ p079za.G invoke(Long l) {
                a(l);
                return p079za.G.a;
            }
        }

        public e(View view, C1100c c1100c) {
            this.a = view;
            this.b = c1100c;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            this.a.setOnClickListener(null);
            Tb.c.y(q1.o(this.a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new jp.tokyodisneyresort.portalapp.utils.Z(new a(this.a, this)));
            this.b.getPremierAccessClickListener().invoke(this.b);
        }
    }

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.details.c$f */
    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/a0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class f implements View.OnClickListener {
        final /* synthetic */ View a;
        final /* synthetic */ C1100c b;

        /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.details.c$f$a */
        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
        public static final class a implements Ka.l<Long, p079za.G> {
            final /* synthetic */ View a;
            final /* synthetic */ f b;

            public a(View view, f fVar) {
                this.a = view;
                this.b = fVar;
            }

            public final void a(Long l) {
                this.a.setOnClickListener(this.b);
            }

            @Override // Ka.l
            public /* bridge */ /* synthetic */ p079za.G invoke(Long l) {
                a(l);
                return p079za.G.a;
            }
        }

        public f(View view, C1100c c1100c) {
            this.a = view;
            this.b = c1100c;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            this.a.setOnClickListener(null);
            Tb.c.y(q1.o(this.a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new jp.tokyodisneyresort.portalapp.utils.Z(new a(this.a, this)));
            this.b.getPriorityPassClickListener().invoke(this.b);
        }
    }

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.details.c$g */
    /* JADX INFO: compiled from: AttractionDetailView.kt */
    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"jp/tokyodisneyresort/portalapp/ui/details/c$g", "Landroid/content/BroadcastReceiver;", "Landroid/content/Context;", "context", "Landroid/content/Intent;", "intent", "Lza/G;", "onReceive", "(Landroid/content/Context;Landroid/content/Intent;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class g extends BroadcastReceiver {
        g() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            C1346t.f(context, "context");
            C1346t.f(intent, "intent");
            String action = intent.getAction();
            if (action != null) {
                int iHashCode = action.hashCode();
                if (iHashCode == -1530327060) {
                    if (action.equals("android.bluetooth.adapter.action.STATE_CHANGED")) {
                        C1100c.this.a0();
                    }
                } else if (iHashCode == -1184851779 && action.equals("android.location.PROVIDERS_CHANGED") && Build.VERSION.SDK_INT <= 30) {
                    C1100c.this.a0();
                }
            }
        }
    }

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.details.c$h */
    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/a0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class h implements View.OnClickListener {
        final /* synthetic */ View a;
        final /* synthetic */ C1100c b;

        /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.details.c$h$a */
        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
        public static final class a implements Ka.l<Long, p079za.G> {
            final /* synthetic */ View a;
            final /* synthetic */ h b;

            public a(View view, h hVar) {
                this.a = view;
                this.b = hVar;
            }

            public final void a(Long l) {
                this.a.setOnClickListener(this.b);
            }

            @Override // Ka.l
            public /* bridge */ /* synthetic */ p079za.G invoke(Long l) {
                a(l);
                return p079za.G.a;
            }
        }

        public h(View view, C1100c c1100c) {
            this.a = view;
            this.b = c1100c;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            this.a.setOnClickListener(null);
            Tb.c.y(q1.o(this.a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new jp.tokyodisneyresort.portalapp.utils.Z(new a(this.a, this)));
            C1100c c1100c = this.b;
            NotificationSettingsActivity.Companion companion = NotificationSettingsActivity.INSTANCE;
            Context context = c1100c.getContext();
            C1346t.e(context, "getContext(...)");
            q1.v(c1100c, NotificationSettingsActivity.Companion.b(companion, context, null, 2, null));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1100c(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C1346t.f(context, "context");
        this.categoryType = jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b.g;
        this.binding = androidx.databinding.f.e(LayoutInflater.from(context), R.layout.custom_attraction_detail, this, true);
        this.settingsReceiver = new g();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final View U(C1100c c1100c, AttractionConditionOperatingV5 it) {
        C1346t.f(it, "it");
        return AbstractC1127u.x(c1100c, new AllNightDayOperationTimeLayoutView.AllNightDayOperationTimeLayoutDate(it.fn(), it.Zm(), it.gn(), C1917c.B(it) ? R.color.b4 : R.color.g3), it.bn(), 0, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final View V(C1100c c1100c, AttractionConditionOperatingV5 it) {
        C1346t.f(it, "it");
        return c1100c.W(it);
    }

    private final View W(AttractionConditionOperatingV5 operating) {
        View viewInflate = getLayoutInflater().inflate(R.layout.layout_guide_time, (ViewGroup) this, false);
        OperationTimeLayoutView operationTimeLayoutView = (OperationTimeLayoutView) viewInflate.findViewById(R.id.operation_time_layout);
        Date dateFn = operating.fn();
        String string = operationTimeLayoutView.getContext().getString(R.string.label_time);
        C1346t.e(string, "getString(...)");
        String strA = jp.tokyodisneyresort.portalapp.utils.M.a(dateFn, string);
        Context context = operationTimeLayoutView.getContext();
        C1346t.e(context, "getContext(...)");
        operationTimeLayoutView.d(strA, C1917c.e(operating, context), operating.gn(), C1917c.B(operating) ? R.color.b4 : R.color.g3);
        View viewFindViewById = viewInflate.findViewById(R.id.guide_label_text);
        C1346t.e(viewFindViewById, "findViewById(...)");
        d1.j((TextView) viewFindViewById, operating.bn());
        C1346t.e(viewInflate, "apply(...)");
        return viewInflate;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a0() {
        if (this.attraction == null) {
            return;
        }
        if (getIsLoggedIn()) {
            AttractionV2 attractionV2 = this.attraction;
            if (attractionV2 == null) {
                C1346t.w("attraction");
                attractionV2 = null;
            }
            if (attractionV2.bn()) {
                LinearLayout rideShotLayout = this.binding.I;
                C1346t.e(rideShotLayout, "rideShotLayout");
                rideShotLayout.setVisibility(0);
                Context context = getContext();
                C1346t.e(context, "getContext(...)");
                if (X(context)) {
                    TextView rideShotSetting = this.binding.K;
                    C1346t.e(rideShotSetting, "rideShotSetting");
                    rideShotSetting.setVisibility(8);
                    this.binding.J.setText(getContext().getString(R.string.label_attraction_ride_shot_message_app_linking_enabled));
                    return;
                }
                TextView rideShotSetting2 = this.binding.K;
                C1346t.e(rideShotSetting2, "rideShotSetting");
                rideShotSetting2.setVisibility(0);
                TextView rideShotSetting3 = this.binding.K;
                C1346t.e(rideShotSetting3, "rideShotSetting");
                rideShotSetting3.setOnClickListener(new h(rideShotSetting3, this));
                this.binding.J.setText(getContext().getString(R.string.label_attraction_ride_shot_message_app_linking_disabled));
                return;
            }
        }
        LinearLayout rideShotLayout2 = this.binding.I;
        C1346t.e(rideShotLayout2, "rideShotLayout");
        rideShotLayout2.setVisibility(8);
    }

    public boolean X(Context context) {
        return L8.e0.a.d(this, context);
    }

    public final void Y() {
        getContext().unregisterReceiver(this.settingsReceiver);
    }

    public final void Z() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.bluetooth.adapter.action.STATE_CHANGED");
        intentFilter.addAction("android.location.PROVIDERS_CHANGED");
        getContext().registerReceiver(this.settingsReceiver, intentFilter);
        a0();
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.details.AbstractC1127u
    public jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b getCategoryType() {
        return this.categoryType;
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.details.AbstractC1127u
    public void setCategoryType(jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b bVar) {
        this.categoryType = bVar;
    }

    /* JADX WARN: Code duplicated, block: B:167:0x0421  */
    @Override // jp.tokyodisneyresort.portalapp.ui.details.AbstractC1127u
    public void u(P7.a facilityInfo, boolean isLoggedIn, boolean isInPark, g8.a openState) {
        AttractionV2 attractionV2;
        AttractionV2 attractionV3;
        boolean z;
        boolean z2;
        List listT0;
        List listT1;
        C1346t.f(facilityInfo, "facilityInfo");
        C1346t.f(openState, "openState");
        setLoggedIn(isLoggedIn);
        AttractionV2 attractionV4 = (AttractionV2) facilityInfo;
        this.attraction = attractionV4;
        a0();
        P7.a aVar = this.attraction;
        AttractionV2 attractionV5 = null;
        if (aVar == null) {
            C1346t.w("attraction");
            aVar = null;
        }
        boolean zM = C1952v.m(aVar, openState);
        AttractionV2 attractionV6 = this.attraction;
        if (attractionV6 == null) {
            C1346t.w("attraction");
            attractionV6 = null;
        }
        Collection collectionDn = attractionV6.dn();
        if (collectionDn.isEmpty()) {
            collectionDn = null;
        }
        if (collectionDn != null && (listT1 = C1321q.T0(collectionDn, new a())) != null) {
            ArrayList arrayList = new ArrayList(C1321q.v(listT1, 10));
            Iterator it = listT1.iterator();
            while (it.hasNext()) {
                arrayList.add(((AttractionEffect) it.next()).getName());
            }
            LinearLayout linearLayout = this.binding.C;
            Context context = getContext();
            C1346t.e(context, "getContext(...)");
            linearLayout.addView(new L8.F(context, R.string.label_details_type, arrayList));
            p079za.G g2 = p079za.G.a;
        }
        P7.a aVar2 = this.attraction;
        if (aVar2 == null) {
            C1346t.w("attraction");
            aVar2 = null;
        }
        LinearLayout explanationItem = this.binding.C;
        C1346t.e(explanationItem, "explanationItem");
        s(aVar2, explanationItem);
        AttractionV2 attractionV7 = this.attraction;
        if (attractionV7 == null) {
            C1346t.w("attraction");
            attractionV7 = null;
        }
        Collection collectionLn = attractionV7.ln();
        if (collectionLn.isEmpty()) {
            collectionLn = null;
        }
        if (collectionLn != null && (listT0 = C1321q.T0(collectionLn, new b())) != null) {
            ArrayList arrayList2 = new ArrayList(C1321q.v(listT0, 10));
            Iterator it2 = listT0.iterator();
            while (it2.hasNext()) {
                arrayList2.add(((Restriction) it2.next()).Zm());
            }
            LinearLayout linearLayout2 = this.binding.C;
            Context context2 = getContext();
            C1346t.e(context2, "getContext(...)");
            linearLayout2.addView(new L8.F(context2, R.string.label_details_restriction, arrayList2));
            p079za.G g3 = p079za.G.a;
        }
        P7.a aVar3 = this.attraction;
        if (aVar3 == null) {
            C1346t.w("attraction");
            aVar3 = null;
        }
        LinearLayout explanationItem2 = this.binding.C;
        C1346t.e(explanationItem2, "explanationItem");
        r(aVar3, explanationItem2);
        P7.a aVar4 = this.attraction;
        if (aVar4 == null) {
            C1346t.w("attraction");
            aVar4 = null;
        }
        TextView notesText = this.binding.G;
        C1346t.e(notesText, "notesText");
        O(aVar4, notesText);
        Button buttonMap = this.binding.y;
        C1346t.e(buttonMap, "buttonMap");
        P7.c cVar = this.attraction;
        if (cVar == null) {
            C1346t.w("attraction");
            cVar = null;
        }
        buttonMap.setVisibility(C1908E0.b(cVar) ? 0 : 8);
        Button buttonMap2 = this.binding.y;
        C1346t.e(buttonMap2, "buttonMap");
        buttonMap2.setOnClickListener(new ViewOnClickListenerC0098c(buttonMap2, this));
        AttractionV2 attractionV8 = this.attraction;
        if (attractionV8 == null) {
            C1346t.w("attraction");
            attractionV2 = null;
        } else {
            attractionV2 = attractionV8;
        }
        Context context3 = getContext();
        C1346t.e(context3, "getContext(...)");
        String strM = C1917c.m(attractionV2, context3, zM, null, 4, null);
        TextView textOperatingStatus = this.binding.Q;
        C1346t.e(textOperatingStatus, "textOperatingStatus");
        d1.j(textOperatingStatus, strM);
        AttractionV2 attractionV9 = this.attraction;
        if (attractionV9 == null) {
            C1346t.w("attraction");
            attractionV3 = null;
        } else {
            attractionV3 = attractionV9;
        }
        Context context4 = getContext();
        C1346t.e(context4, "getContext(...)");
        Spanned spannedG = C1917c.g(attractionV3, context4, zM, null, 4, null);
        TextView standByTime = this.binding.M;
        C1346t.e(standByTime, "standByTime");
        d1.j(standByTime, spannedG);
        if (this.isSnapPhoto) {
            AttractionV2 attractionV10 = this.attraction;
            if (attractionV10 == null) {
                C1346t.w("attraction");
                attractionV10 = null;
            }
            Context context5 = getContext();
            C1346t.e(context5, "getContext(...)");
            String strW = C1917c.w(attractionV10, context5, zM);
            TextView textView = this.binding.U;
            C1346t.c(textView);
            d1.j(textView, strW);
            textView.setCompoundDrawablesWithIntrinsicBounds(R.drawable.icon_photo_spot_03, 0, 0, 0);
            int i = R.dimen.size_4_dp;
            Context context6 = textView.getContext();
            C1346t.e(context6, "getContext(...)");
            textView.setCompoundDrawablePadding(P0.c(i, context6));
            p079za.G g4 = p079za.G.a;
        } else {
            TextView textView2 = this.binding.U;
            AttractionV2 attractionV11 = this.attraction;
            if (attractionV11 == null) {
                C1346t.w("attraction");
                attractionV11 = null;
            }
            Context context7 = textView2.getContext();
            C1346t.e(context7, "getContext(...)");
            textView2.setText(C1917c.x(attractionV11, context7, zM));
            textView2.setCompoundDrawablesWithIntrinsicBounds(R.drawable.icon_32_sbp_orange, 0, 0, 0);
            CharSequence text = textView2.getText();
            C1346t.e(text, "getText(...)");
            if (text.length() > 0) {
                int i2 = R.dimen.size_4_dp;
                Context context8 = textView2.getContext();
                C1346t.e(context8, "getContext(...)");
                textView2.setCompoundDrawablePadding(P0.c(i2, context8));
            }
            C1346t.c(textView2);
            AttractionV2 attractionV12 = this.attraction;
            if (attractionV12 == null) {
                C1346t.w("attraction");
                attractionV12 = null;
            }
            textView2.setVisibility(attractionV12.nn() ? 0 : 8);
            p079za.G g5 = p079za.G.a;
            TextView textView3 = this.binding.S;
            AttractionV2 attractionV13 = this.attraction;
            if (attractionV13 == null) {
                C1346t.w("attraction");
                attractionV13 = null;
            }
            Context context9 = textView3.getContext();
            C1346t.e(context9, "getContext(...)");
            textView3.setText(C1917c.s(attractionV13, context9, zM));
            textView3.setCompoundDrawablesWithIntrinsicBounds(R.drawable.icon_32_dpa_orange, 0, 0, 0);
            CharSequence text2 = textView3.getText();
            C1346t.e(text2, "getText(...)");
            if (text2.length() > 0) {
                int i3 = R.dimen.size_4_dp;
                Context context10 = textView3.getContext();
                C1346t.e(context10, "getContext(...)");
                textView3.setCompoundDrawablePadding(P0.c(i3, context10));
            }
            C1346t.c(textView3);
            AttractionV2 attractionV14 = this.attraction;
            if (attractionV14 == null) {
                C1346t.w("attraction");
                attractionV14 = null;
            }
            textView3.setVisibility(attractionV14.jn() ? 0 : 8);
            TextView textView4 = this.binding.T;
            AttractionV2 attractionV15 = this.attraction;
            if (attractionV15 == null) {
                C1346t.w("attraction");
                attractionV15 = null;
            }
            Context context11 = textView4.getContext();
            C1346t.e(context11, "getContext(...)");
            textView4.setText(C1917c.t(attractionV15, context11, zM));
            textView4.setCompoundDrawablesWithIntrinsicBounds(R.drawable.icon_32_pp_orange, 0, 0, 0);
            CharSequence text3 = textView4.getText();
            C1346t.e(text3, "getText(...)");
            if (text3.length() > 0) {
                int i4 = R.dimen.size_4_dp;
                Context context12 = textView4.getContext();
                C1346t.e(context12, "getContext(...)");
                textView4.setCompoundDrawablePadding(P0.c(i4, context12));
            }
            C1346t.c(textView4);
            AttractionV2 attractionV16 = this.attraction;
            if (attractionV16 == null) {
                C1346t.w("attraction");
                attractionV16 = null;
            }
            textView4.setVisibility(attractionV16.kn() ? 0 : 8);
            Button buttonFastPass = this.binding.x;
            C1346t.e(buttonFastPass, "buttonFastPass");
            AttractionV2 attractionV17 = this.attraction;
            if (attractionV17 == null) {
                C1346t.w("attraction");
                attractionV17 = null;
            }
            buttonFastPass.setVisibility(attractionV17.nn() ? 0 : 8);
            Button buttonFastPass2 = this.binding.x;
            C1346t.e(buttonFastPass2, "buttonFastPass");
            buttonFastPass2.setOnClickListener(new d(buttonFastPass2, this));
            Button buttonPremierAccess = this.binding.z;
            C1346t.e(buttonPremierAccess, "buttonPremierAccess");
            AttractionV2 attractionV18 = this.attraction;
            if (attractionV18 == null) {
                C1346t.w("attraction");
                attractionV18 = null;
            }
            buttonPremierAccess.setVisibility(attractionV18.jn() ? 0 : 8);
            Button buttonPremierAccess2 = this.binding.z;
            C1346t.e(buttonPremierAccess2, "buttonPremierAccess");
            buttonPremierAccess2.setOnClickListener(new e(buttonPremierAccess2, this));
            Button buttonPriorityPass = this.binding.A;
            C1346t.e(buttonPriorityPass, "buttonPriorityPass");
            AttractionV2 attractionV19 = this.attraction;
            if (attractionV19 == null) {
                C1346t.w("attraction");
                attractionV19 = null;
            }
            buttonPriorityPass.setVisibility(attractionV19.kn() ? 0 : 8);
            Button buttonPriorityPass2 = this.binding.A;
            C1346t.e(buttonPriorityPass2, "buttonPriorityPass");
            buttonPriorityPass2.setOnClickListener(new f(buttonPriorityPass2, this));
        }
        LinearLayout statusLayout = this.binding.O;
        C1346t.e(statusLayout, "statusLayout");
        LinearLayout statusLayout2 = this.binding.O;
        C1346t.e(statusLayout2, "statusLayout");
        statusLayout.setVisibility(r1.a(statusLayout2) ? 0 : 8);
        LinearLayout menuButtonContainer = this.binding.F;
        C1346t.e(menuButtonContainer, "menuButtonContainer");
        LinearLayout menuButtonContainer2 = this.binding.F;
        C1346t.e(menuButtonContainer2, "menuButtonContainer");
        menuButtonContainer.setVisibility(r1.a(menuButtonContainer2) ? 0 : 8);
        AttractionV2 attractionV20 = this.attraction;
        if (attractionV20 == null) {
            C1346t.w("attraction");
            attractionV20 = null;
        }
        boolean zA = openState.a(attractionV20.K6());
        AttractionV2 attractionV21 = this.attraction;
        if (attractionV21 == null) {
            C1346t.w("attraction");
        } else {
            attractionV5 = attractionV21;
        }
        List<AttractionConditionOperatingV5> listD = C1917c.d(attractionV5, zM);
        if (listD != null && listD.isEmpty()) {
            z = false;
            break;
        }
        Iterator<T> it3 = listD.iterator();
        while (true) {
            if (!it3.hasNext()) {
                z = false;
                break;
            } else if (((AttractionConditionOperatingV5) it3.next()).an() != O7.L.c) {
                z = true;
                break;
            }
        }
        this.binding.E.setDividerDrawable((zA || z) ? androidx.core.content.a.e(getContext(), R.drawable.divider_16dp) : androidx.core.content.a.e(getContext(), R.drawable.divider_8dp));
        if (zA) {
            LinearLayout layoutTimeOpen = this.binding.E;
            C1346t.e(layoutTimeOpen, "layoutTimeOpen");
        } else {
            LinearLayout layoutTimeOpen2 = this.binding.E;
            C1346t.e(layoutTimeOpen2, "layoutTimeOpen");
        }
        TextView textAllNightDay = this.binding.P;
        C1346t.e(textAllNightDay, "textAllNightDay");
        if (zA) {
            LinearLayout layoutTimeOpen3 = this.binding.E;
            C1346t.e(layoutTimeOpen3, "layoutTimeOpen");
            z2 = r1.a(layoutTimeOpen3);
        }
        textAllNightDay.setVisibility(z2 ? 0 : 8);
        LinearLayout layoutTimeOpen4 = this.binding.E;
        C1346t.e(layoutTimeOpen4, "layoutTimeOpen");
        LinearLayout layoutTimeOpen5 = this.binding.E;
        C1346t.e(layoutTimeOpen5, "layoutTimeOpen");
        layoutTimeOpen4.setVisibility(r1.a(layoutTimeOpen5) ? 0 : 8);
        LinearLayout standByTimeLayout = this.binding.N;
        C1346t.e(standByTimeLayout, "standByTimeLayout");
        LinearLayout standByTimeLayout2 = this.binding.N;
        C1346t.e(standByTimeLayout2, "standByTimeLayout");
        standByTimeLayout.setVisibility(r1.a(standByTimeLayout2) ? 0 : 8);
        LinearLayout overviewLayout = this.binding.H;
        C1346t.e(overviewLayout, "overviewLayout");
        LinearLayout overviewLayout2 = this.binding.H;
        C1346t.e(overviewLayout2, "overviewLayout");
        overviewLayout.setVisibility(r1.a(overviewLayout2) ? 0 : 8);
        getGaTracker().Y("Facility_Detail_Attraction_", attractionV4.Zm());
        w7.d dVar = w7.d.a;
        Context context13 = getContext();
        C1346t.e(context13, "getContext(...)");
        dVar.l(context13, w7.b.x, attractionV4.a4());
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C1100c(Context context, boolean z) {
        this(context, null, 0);
        C1346t.f(context, "context");
        this.isSnapPhoto = z;
    }
}
