package jp.tokyodisneyresort.portalapp.ui.main.my;

import U7.C1913Y0;
import U7.C1942q;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.util.Date;
import java.util.concurrent.TimeUnit;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.domain.realm.SmartKeyRealmObject;
import jp.tokyodisneyresort.portalapp.ui.onlinecheckin.OnlineCheckInActivity;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: compiled from: OnlineCheckInCardView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0012\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R.\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\u0013\u001a\u0004\u0018\u00010\n8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u000eR$\u0010 \u001a\u0004\u0018\u00010\u00198\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001f¨\u0006!"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/main/my/E3;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Ljp/tokyodisneyresort/portalapp/domain/realm/SmartKeyRealmObject;", "smartKey", "Lza/G;", "setLayout", "(Ljp/tokyodisneyresort/portalapp/domain/realm/SmartKeyRealmObject;)V", "Lx7/X1;", "a", "Lx7/X1;", "binding", "value", "b", "Ljp/tokyodisneyresort/portalapp/domain/realm/SmartKeyRealmObject;", "getSmartKey", "()Ljp/tokyodisneyresort/portalapp/domain/realm/SmartKeyRealmObject;", "setSmartKey", "Ljava/util/Date;", "c", "Ljava/util/Date;", "getSelectedDate", "()Ljava/util/Date;", "setSelectedDate", "(Ljava/util/Date;)V", "selectedDate", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class E3 extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final x7.X1 binding;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private SmartKeyRealmObject smartKey;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private Date selectedDate;

    /* JADX INFO: compiled from: OnlineCheckInCardView.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[O7.G.values().length];
            try {
                iArr[O7.G.b.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[O7.G.e.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[O7.G.c.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[O7.G.d.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[O7.G.h.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[O7.G.g.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[O7.G.f.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[O7.G.j.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[O7.G.k.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[O7.G.i.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            a = iArr;
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/a0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class b implements View.OnClickListener {
        final /* synthetic */ View a;
        final /* synthetic */ E3 b;
        final /* synthetic */ Context c;

        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
        public static final class a implements Ka.l<Long, p079za.G> {
            final /* synthetic */ View a;
            final /* synthetic */ b b;

            public a(View view, b bVar) {
                this.a = view;
                this.b = bVar;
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

        public b(View view, E3 e3, Context context) {
            this.a = view;
            this.b = e3;
            this.c = context;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            this.a.setOnClickListener(null);
            Tb.c.y(U7.q1.o(this.a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new jp.tokyodisneyresort.portalapp.utils.Z(new a(this.a, this)));
            SmartKeyRealmObject smartKey = this.b.getSmartKey();
            if (smartKey != null) {
                U7.q1.w(this.b, OnlineCheckInActivity.INSTANCE.a(this.c, smartKey.getId(), this.b.getSelectedDate()), 1201);
            }
        }
    }

    public /* synthetic */ E3(Context context, AttributeSet attributeSet, int i, int i2, C1338k c1338k) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    private static final void a(E3 e3, SmartKeyRealmObject smartKeyRealmObject) {
        e3.binding.x.setImageResource(C1913Y0.j(smartKeyRealmObject));
        e3.binding.B.setText(e3.getContext().getString(R.string.label_smart_check_in_card_checkin));
    }

    private final void setLayout(SmartKeyRealmObject smartKey) {
        this.binding.z.setImageResource(C1913Y0.k(smartKey));
        TextView textStatus = this.binding.B;
        C1346t.e(textStatus, "textStatus");
        U7.d1.d(textStatus, C1913Y0.o(smartKey));
        Drawable background = this.binding.B.getBackground();
        C1346t.e(background, "getBackground(...)");
        int iN = C1913Y0.n(smartKey);
        Context context = getContext();
        C1346t.e(context, "getContext(...)");
        C1942q.a(background, U7.P0.a(iN, context));
        O7.G gOn = smartKey.on();
        switch (gOn == null ? -1 : a.a[gOn.ordinal()]) {
            case WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY /* 1 */:
                if (smartKey.Zm()) {
                    this.binding.x.setImageResource(C1913Y0.j(smartKey));
                    this.binding.B.setText(getContext().getString(R.string.label_smart_check_in_card_system_checkin));
                }
                break;
            case WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK /* 2 */:
            case 3:
                this.binding.x.setImageResource(C1913Y0.j(smartKey));
                this.binding.B.setText(getContext().getString(R.string.label_smart_check_in_card_system_checkin));
                break;
            case 4:
                this.binding.x.setImageResource(C1913Y0.j(smartKey));
                this.binding.B.setText(getContext().getString(R.string.label_smart_check_in_card_precheckin));
                break;
            case 5:
            case 6:
                this.binding.x.setImageResource(C1913Y0.j(smartKey));
                this.binding.B.setText(getContext().getString(R.string.label_smart_check_in_card_attention));
                break;
            case 7:
            case 8:
                a(this, smartKey);
                break;
            case 9:
                this.binding.x.setImageResource(C1913Y0.j(smartKey));
                this.binding.B.setText(getContext().getString(R.string.label_smart_check_in_card_departure_change));
                break;
            case 10:
                Context context2 = getContext();
                C1346t.e(context2, "getContext(...)");
                SmartKeyRealmObject smartKeyRealmObject = C1913Y0.h(smartKey, context2) ? smartKey : null;
                if (smartKeyRealmObject == null) {
                    a(this, smartKey);
                } else {
                    this.binding.x.setImageResource(C1913Y0.l(smartKey));
                    ImageView imageHotelLogo = this.binding.z;
                    C1346t.e(imageHotelLogo, "imageHotelLogo");
                    imageHotelLogo.setVisibility(8);
                    TextView textStatus2 = this.binding.B;
                    C1346t.e(textStatus2, "textStatus");
                    textStatus2.setVisibility(8);
                    ImageView imageHotelKeyLogo = this.binding.y;
                    C1346t.e(imageHotelKeyLogo, "imageHotelKeyLogo");
                    imageHotelKeyLogo.setVisibility(0);
                    this.binding.y.setImageResource(C1913Y0.m(smartKey));
                    ConstraintLayout roomNumber = this.binding.A;
                    C1346t.e(roomNumber, "roomNumber");
                    roomNumber.setVisibility(0);
                    this.binding.A.L(smartKey.un(), smartKey.hn(), smartKey.an(), Integer.valueOf(C1913Y0.x(smartKey)));
                    TextView textStayLength = this.binding.C;
                    C1346t.e(textStayLength, "textStayLength");
                    int i = R.string.label_online_check_in_card_stay_format;
                    Date dateCn = smartKeyRealmObject.cn();
                    String string = getContext().getString(R.string.label_online_check_in_card_stay_date_format);
                    C1346t.e(string, "getString(...)");
                    String strA = jp.tokyodisneyresort.portalapp.utils.M.a(dateCn, string);
                    Date dateDn = smartKeyRealmObject.dn();
                    String string2 = getContext().getString(R.string.label_online_check_in_card_stay_date_format);
                    C1346t.e(string2, "getString(...)");
                    U7.d1.i(textStayLength, i, strA, jp.tokyodisneyresort.portalapp.utils.M.a(dateDn, string2));
                    TextView textStayLength2 = this.binding.C;
                    C1346t.e(textStayLength2, "textStayLength");
                    U7.d1.d(textStayLength2, C1913Y0.x(smartKeyRealmObject));
                }
                break;
            default:
                setVisibility(8);
                break;
        }
    }

    public final Date getSelectedDate() {
        return this.selectedDate;
    }

    public final SmartKeyRealmObject getSmartKey() {
        return this.smartKey;
    }

    public final void setSelectedDate(Date date) {
        this.selectedDate = date;
    }

    public final void setSmartKey(SmartKeyRealmObject smartKeyRealmObject) {
        if (C1346t.a(this.smartKey, smartKeyRealmObject)) {
            return;
        }
        this.smartKey = smartKeyRealmObject;
        if (smartKeyRealmObject != null) {
            setLayout(smartKeyRealmObject);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public E3(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C1346t.f(context, "context");
        this.binding = androidx.databinding.f.e(LayoutInflater.from(context), R.layout.custom_online_check_in_card, this, true);
        setOnClickListener(new b(this, this, context));
    }
}
