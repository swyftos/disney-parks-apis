package P6;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.text.Html;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.mikepenz.aboutlibraries.R$attr;
import com.mikepenz.aboutlibraries.R$color;
import com.mikepenz.aboutlibraries.R$id;
import com.mikepenz.aboutlibraries.R$layout;
import com.mikepenz.aboutlibraries.R$string;
import com.mikepenz.aboutlibraries.R$styleable;
import java.util.List;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.AbstractC4450v;
import p144kotlin.jvm.internal.C4448t;
import p337za.G;

/* JADX INFO: compiled from: HeaderItem.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0015\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001.B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00002\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\u00002\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00002\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0011\u0010\u0012J%\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0013\u001a\u00020\u00022\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001c\u001a\u00020\u00022\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001dR\"\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010\u0006R\u0018\u0010\b\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$R\u0018\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(R\u0014\u0010+\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b)\u0010*R\u0014\u0010-\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b,\u0010*¨\u0006/"}, d2 = {"LP6/f;", "LT6/a;", "LP6/f$a;", "LM6/d;", "libsBuilder", "<init>", "(LM6/d;)V", "", "aboutVersionCode", "B", "(Ljava/lang/Integer;)LP6/f;", "", "aboutVersionName", "C", "(Ljava/lang/String;)LP6/f;", "Landroid/graphics/drawable/Drawable;", "aboutIcon", "A", "(Landroid/graphics/drawable/Drawable;)LP6/f;", "holder", "", "", "payloads", "Lza/G;", "s", "(LP6/f$a;Ljava/util/List;)V", "Landroid/view/View;", "v", "z", "(Landroid/view/View;)LP6/f$a;", "f", "LM6/d;", "y", "()LM6/d;", "setLibsBuilder", "g", "Ljava/lang/Integer;", "h", "Ljava/lang/String;", "i", "Landroid/graphics/drawable/Drawable;", "getType", "()I", "type", "l", "layoutRes", "a", "aboutlibraries"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class f extends T6.a<a> {

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private M6.d libsBuilder;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private Integer aboutVersionCode;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private String aboutVersionName;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private Drawable aboutIcon;

    /* JADX INFO: compiled from: HeaderItem.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0017\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\"\u0010\r\u001a\u00020\u00068\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\"\u0010\u0015\u001a\u00020\u000e8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\"\u0010\u001b\u001a\u00020\u00028\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u0005R\"\u0010#\u001a\u00020\u001c8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\"\u0010'\u001a\u00020\u001c8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b$\u0010\u001e\u001a\u0004\b%\u0010 \"\u0004\b&\u0010\"R\"\u0010*\u001a\u00020\u001c8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u001e\u001a\u0004\b(\u0010 \"\u0004\b)\u0010\"R\"\u0010.\u001a\u00020\u000e8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b+\u0010\u0010\u001a\u0004\b,\u0010\u0012\"\u0004\b-\u0010\u0014R\"\u00100\u001a\u00020\u00028\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\t\u0010\u0017\u001a\u0004\b+\u0010\u0019\"\u0004\b/\u0010\u0005R\"\u00102\u001a\u00020\u000e8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010\u0010\u001a\u0004\b$\u0010\u0012\"\u0004\b1\u0010\u0014¨\u00063"}, d2 = {"LP6/f$a;", "Landroidx/recyclerview/widget/RecyclerView$F;", "Landroid/view/View;", "headerView", "<init>", "(Landroid/view/View;)V", "Landroid/widget/ImageView;", "a", "Landroid/widget/ImageView;", "h", "()Landroid/widget/ImageView;", "setAboutIcon$aboutlibraries", "(Landroid/widget/ImageView;)V", "aboutIcon", "Landroid/widget/TextView;", "b", "Landroid/widget/TextView;", "f", "()Landroid/widget/TextView;", "setAboutAppName$aboutlibraries", "(Landroid/widget/TextView;)V", "aboutAppName", "c", "Landroid/view/View;", "l", "()Landroid/view/View;", "setAboutSpecialContainer$aboutlibraries", "aboutSpecialContainer", "Landroid/widget/Button;", "d", "Landroid/widget/Button;", "i", "()Landroid/widget/Button;", "setAboutSpecial1$aboutlibraries", "(Landroid/widget/Button;)V", "aboutSpecial1", "e", "j", "setAboutSpecial2$aboutlibraries", "aboutSpecial2", "k", "setAboutSpecial3$aboutlibraries", "aboutSpecial3", "g", "m", "setAboutVersion$aboutlibraries", "aboutVersion", "setAboutDivider$aboutlibraries", "aboutDivider", "setAboutAppDescription$aboutlibraries", "aboutAppDescription", "aboutlibraries"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class a extends RecyclerView.F {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private ImageView aboutIcon;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private TextView aboutAppName;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private View aboutSpecialContainer;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
        private Button aboutSpecial1;

        /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
        private Button aboutSpecial2;

        /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
        private Button aboutSpecial3;

        /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
        private TextView aboutVersion;

        /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
        private View aboutDivider;

        /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
        private TextView aboutAppDescription;

        /* JADX INFO: renamed from: P6.f$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: HeaderItem.kt */
        @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroid/content/res/TypedArray;", "it", "Lza/G;", "<anonymous>", "(Landroid/content/res/TypedArray;)V"}, k = 3, mv = {1, 5, 1})
        static final class C0101a extends AbstractC4450v implements Ka.l<TypedArray, G> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ Context f9841b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0101a(Context context) {
                super(1);
                this.f9841b = context;
            }

            public final void a(TypedArray it) {
                C4448t.f(it, "it");
                a.this.getAboutAppName().setTextColor(it.getColorStateList(R$styleable.AboutLibraries_aboutLibrariesDescriptionTitle));
                a.this.getAboutVersion().setTextColor(it.getColorStateList(R$styleable.AboutLibraries_aboutLibrariesDescriptionText));
                a.this.getAboutAppDescription().setTextColor(it.getColorStateList(R$styleable.AboutLibraries_aboutLibrariesDescriptionText));
                View aboutDivider = a.this.getAboutDivider();
                int i10 = R$styleable.AboutLibraries_aboutLibrariesDescriptionDivider;
                Context ctx = this.f9841b;
                C4448t.e(ctx, "ctx");
                int i11 = R$attr.aboutLibrariesDescriptionDivider;
                Context ctx2 = this.f9841b;
                C4448t.e(ctx2, "ctx");
                aboutDivider.setBackgroundColor(it.getColor(i10, Q6.f.l(ctx, i11, Q6.f.j(ctx2, R$color.about_libraries_dividerLight_openSource))));
                a.this.getAboutSpecial1().setTextColor(it.getColorStateList(R$styleable.AboutLibraries_aboutLibrariesSpecialButtonText));
                a.this.getAboutSpecial2().setTextColor(it.getColorStateList(R$styleable.AboutLibraries_aboutLibrariesSpecialButtonText));
                a.this.getAboutSpecial3().setTextColor(it.getColorStateList(R$styleable.AboutLibraries_aboutLibrariesSpecialButtonText));
            }

            @Override // Ka.l
            public /* bridge */ /* synthetic */ G invoke(TypedArray typedArray) {
                a(typedArray);
                return G.f62060a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(View headerView) {
            super(headerView);
            C4448t.f(headerView, "headerView");
            View viewFindViewById = headerView.findViewById(R$id.aboutIcon);
            if (viewFindViewById == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.widget.ImageView");
            }
            this.aboutIcon = (ImageView) viewFindViewById;
            View viewFindViewById2 = headerView.findViewById(R$id.aboutName);
            if (viewFindViewById2 == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.widget.TextView");
            }
            this.aboutAppName = (TextView) viewFindViewById2;
            View viewFindViewById3 = headerView.findViewById(R$id.aboutSpecialContainer);
            C4448t.e(viewFindViewById3, "headerView.findViewById(…id.aboutSpecialContainer)");
            this.aboutSpecialContainer = viewFindViewById3;
            View viewFindViewById4 = headerView.findViewById(R$id.aboutSpecial1);
            if (viewFindViewById4 == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.widget.Button");
            }
            this.aboutSpecial1 = (Button) viewFindViewById4;
            View viewFindViewById5 = headerView.findViewById(R$id.aboutSpecial2);
            if (viewFindViewById5 == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.widget.Button");
            }
            this.aboutSpecial2 = (Button) viewFindViewById5;
            View viewFindViewById6 = headerView.findViewById(R$id.aboutSpecial3);
            if (viewFindViewById6 == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.widget.Button");
            }
            this.aboutSpecial3 = (Button) viewFindViewById6;
            View viewFindViewById7 = headerView.findViewById(R$id.aboutVersion);
            if (viewFindViewById7 == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.widget.TextView");
            }
            this.aboutVersion = (TextView) viewFindViewById7;
            View viewFindViewById8 = headerView.findViewById(R$id.aboutDivider);
            C4448t.e(viewFindViewById8, "headerView.findViewById(R.id.aboutDivider)");
            this.aboutDivider = viewFindViewById8;
            View viewFindViewById9 = headerView.findViewById(R$id.aboutDescription);
            if (viewFindViewById9 == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.widget.TextView");
            }
            this.aboutAppDescription = (TextView) viewFindViewById9;
            Context ctx = this.itemView.getContext();
            C4448t.e(ctx, "ctx");
            Q6.f.p(ctx, null, 0, 0, new C0101a(ctx), 7, null);
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final TextView getAboutAppDescription() {
            return this.aboutAppDescription;
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final TextView getAboutAppName() {
            return this.aboutAppName;
        }

        /* JADX INFO: renamed from: g, reason: from getter */
        public final View getAboutDivider() {
            return this.aboutDivider;
        }

        /* JADX INFO: renamed from: h, reason: from getter */
        public final ImageView getAboutIcon() {
            return this.aboutIcon;
        }

        /* JADX INFO: renamed from: i, reason: from getter */
        public final Button getAboutSpecial1() {
            return this.aboutSpecial1;
        }

        /* JADX INFO: renamed from: j, reason: from getter */
        public final Button getAboutSpecial2() {
            return this.aboutSpecial2;
        }

        /* JADX INFO: renamed from: k, reason: from getter */
        public final Button getAboutSpecial3() {
            return this.aboutSpecial3;
        }

        /* JADX INFO: renamed from: l, reason: from getter */
        public final View getAboutSpecialContainer() {
            return this.aboutSpecialContainer;
        }

        /* JADX INFO: renamed from: m, reason: from getter */
        public final TextView getAboutVersion() {
            return this.aboutVersion;
        }
    }

    public f(M6.d libsBuilder) {
        C4448t.f(libsBuilder, "libsBuilder");
        this.libsBuilder = libsBuilder;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void t(View view) {
        M6.e.f8809a.e();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean u(View view) {
        M6.e.f8809a.e();
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void v(f this$0, Context context, View view) {
        C4448t.f(this$0, "this$0");
        M6.e.f8809a.e();
        if (TextUtils.isEmpty(this$0.getLibsBuilder().getAboutAppSpecial1Description())) {
            return;
        }
        try {
            androidx.appcompat.app.b bVarCreate = new androidx.appcompat.app.b.a(context).d(Html.fromHtml(this$0.getLibsBuilder().getAboutAppSpecial1Description())).create();
            C4448t.e(bVarCreate, "Builder(ctx)\n           …                .create()");
            bVarCreate.show();
            TextView textView = (TextView) bVarCreate.findViewById(R.id.message);
            if (textView != null) {
                textView.setMovementMethod(LinkMovementMethod.getInstance());
            }
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void w(f this$0, Context context, View view) {
        C4448t.f(this$0, "this$0");
        M6.e.f8809a.e();
        if (TextUtils.isEmpty(this$0.getLibsBuilder().getAboutAppSpecial2Description())) {
            return;
        }
        try {
            androidx.appcompat.app.b bVarCreate = new androidx.appcompat.app.b.a(context).d(Html.fromHtml(this$0.getLibsBuilder().getAboutAppSpecial2Description())).create();
            C4448t.e(bVarCreate, "Builder(ctx)\n           …                .create()");
            bVarCreate.show();
            TextView textView = (TextView) bVarCreate.findViewById(R.id.message);
            if (textView != null) {
                textView.setMovementMethod(LinkMovementMethod.getInstance());
            }
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void x(f this$0, Context context, View view) {
        C4448t.f(this$0, "this$0");
        M6.e.f8809a.e();
        if (TextUtils.isEmpty(this$0.getLibsBuilder().getAboutAppSpecial3Description())) {
            return;
        }
        try {
            androidx.appcompat.app.b bVarCreate = new androidx.appcompat.app.b.a(context).d(Html.fromHtml(this$0.getLibsBuilder().getAboutAppSpecial3Description())).create();
            C4448t.e(bVarCreate, "Builder(ctx)\n           …                .create()");
            bVarCreate.show();
            TextView textView = (TextView) bVarCreate.findViewById(R.id.message);
            if (textView != null) {
                textView.setMovementMethod(LinkMovementMethod.getInstance());
            }
        } catch (Exception unused) {
        }
    }

    public final f A(Drawable aboutIcon) {
        this.aboutIcon = aboutIcon;
        return this;
    }

    public final f B(Integer aboutVersionCode) {
        this.aboutVersionCode = aboutVersionCode;
        return this;
    }

    public final f C(String aboutVersionName) {
        this.aboutVersionName = aboutVersionName;
        return this;
    }

    @Override // R6.l
    public int getType() {
        return R$id.header_item_id;
    }

    @Override // T6.a
    public int l() {
        return R$layout.listheader_opensource;
    }

    @Override // T6.b, R6.l
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public void h(a holder, List<? extends Object> payloads) {
        C4448t.f(holder, "holder");
        C4448t.f(payloads, "payloads");
        super.h(holder, payloads);
        final Context context = holder.itemView.getContext();
        if (!this.libsBuilder.getAboutShowIcon() || this.aboutIcon == null) {
            holder.getAboutIcon().setVisibility(8);
        } else {
            holder.getAboutIcon().setImageDrawable(this.aboutIcon);
            holder.getAboutIcon().setOnClickListener(new View.OnClickListener() { // from class: P6.a
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    f.t(view);
                }
            });
            holder.getAboutIcon().setOnLongClickListener(new View.OnLongClickListener() { // from class: P6.b
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view) {
                    return f.u(view);
                }
            });
        }
        String aboutAppName = this.libsBuilder.getAboutAppName();
        if (aboutAppName == null || aboutAppName.length() == 0) {
            holder.getAboutAppName().setVisibility(8);
        } else {
            holder.getAboutAppName().setText(this.libsBuilder.getAboutAppName());
        }
        holder.getAboutSpecialContainer().setVisibility(8);
        holder.getAboutSpecial1().setVisibility(8);
        holder.getAboutSpecial2().setVisibility(8);
        holder.getAboutSpecial3().setVisibility(8);
        if (!TextUtils.isEmpty(this.libsBuilder.getAboutAppSpecial1())) {
            if (TextUtils.isEmpty(this.libsBuilder.getAboutAppSpecial1Description())) {
                M6.e.f8809a.e();
            } else {
                holder.getAboutSpecial1().setText(this.libsBuilder.getAboutAppSpecial1());
                Ka.l<TextView, G> lVarF = M6.e.f8809a.f();
                if (lVarF != null) {
                    lVarF.invoke(holder.getAboutSpecial1());
                }
                holder.getAboutSpecial1().setVisibility(0);
                holder.getAboutSpecial1().setOnClickListener(new View.OnClickListener() { // from class: P6.c
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        f.v(this.f9821a, context, view);
                    }
                });
                holder.getAboutSpecialContainer().setVisibility(0);
            }
        }
        if (!TextUtils.isEmpty(this.libsBuilder.getAboutAppSpecial2())) {
            if (TextUtils.isEmpty(this.libsBuilder.getAboutAppSpecial2Description())) {
                M6.e.f8809a.e();
            } else {
                holder.getAboutSpecial2().setText(this.libsBuilder.getAboutAppSpecial2());
                Ka.l<TextView, G> lVarF2 = M6.e.f8809a.f();
                if (lVarF2 != null) {
                    lVarF2.invoke(holder.getAboutSpecial2());
                }
                holder.getAboutSpecial2().setVisibility(0);
                holder.getAboutSpecial2().setOnClickListener(new View.OnClickListener() { // from class: P6.d
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        f.w(this.f9823a, context, view);
                    }
                });
                holder.getAboutSpecialContainer().setVisibility(0);
            }
        }
        if (!TextUtils.isEmpty(this.libsBuilder.getAboutAppSpecial3())) {
            if (TextUtils.isEmpty(this.libsBuilder.getAboutAppSpecial3Description())) {
                M6.e.f8809a.e();
            } else {
                holder.getAboutSpecial3().setText(this.libsBuilder.getAboutAppSpecial3());
                Ka.l<TextView, G> lVarF3 = M6.e.f8809a.f();
                if (lVarF3 != null) {
                    lVarF3.invoke(holder.getAboutSpecial3());
                }
                holder.getAboutSpecial3().setVisibility(0);
                holder.getAboutSpecial3().setOnClickListener(new View.OnClickListener() { // from class: P6.e
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        f.x(this.f9825a, context, view);
                    }
                });
                holder.getAboutSpecialContainer().setVisibility(0);
            }
        }
        if (this.libsBuilder.getAboutVersionString().length() > 0) {
            holder.getAboutVersion().setText(this.libsBuilder.getAboutVersionString());
        } else if (this.libsBuilder.getAboutShowVersion()) {
            holder.getAboutVersion().setText(context.getString(R$string.version) + ' ' + ((Object) this.aboutVersionName) + " (" + this.aboutVersionCode + ')');
        } else if (this.libsBuilder.getAboutShowVersionName()) {
            holder.getAboutVersion().setText(context.getString(R$string.version) + ' ' + ((Object) this.aboutVersionName));
        } else if (this.libsBuilder.getAboutShowVersionCode()) {
            holder.getAboutVersion().setText(context.getString(R$string.version) + ' ' + this.aboutVersionCode);
        } else {
            holder.getAboutVersion().setVisibility(8);
        }
        String aboutDescription = this.libsBuilder.getAboutDescription();
        if (aboutDescription == null || aboutDescription.length() == 0) {
            holder.getAboutAppDescription().setVisibility(8);
        } else {
            holder.getAboutAppDescription().setText(Html.fromHtml(this.libsBuilder.getAboutDescription()));
            Ka.l<TextView, G> lVarF4 = M6.e.f8809a.f();
            if (lVarF4 != null) {
                lVarF4.invoke(holder.getAboutAppDescription());
            }
            holder.getAboutAppDescription().setMovementMethod(Q6.d.INSTANCE.a());
        }
        if ((!this.libsBuilder.getAboutShowIcon() && !this.libsBuilder.getAboutShowVersion()) || TextUtils.isEmpty(this.libsBuilder.getAboutDescription())) {
            holder.getAboutDivider().setVisibility(8);
        }
        M6.e.f8809a.d();
    }

    /* JADX INFO: renamed from: y, reason: from getter */
    public final M6.d getLibsBuilder() {
        return this.libsBuilder;
    }

    @Override // T6.a
    /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
    public a m(View v10) {
        C4448t.f(v10, "v");
        return new a(v10);
    }
}
