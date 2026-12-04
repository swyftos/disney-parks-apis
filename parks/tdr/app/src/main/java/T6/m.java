package T6;

import S6.Library;
import S6.License;
import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.card.MaterialCardView;
import com.mikepenz.aboutlibraries.R$attr;
import com.mikepenz.aboutlibraries.R$color;
import com.mikepenz.aboutlibraries.R$id;
import com.mikepenz.aboutlibraries.R$layout;
import com.mikepenz.aboutlibraries.R$styleable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.t;
import kotlin.jvm.internal.v;
import za.G;

/* JADX INFO: compiled from: LibraryItem.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001*B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0011\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0011\u0010\u000fJ'\u0010\u0012\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J%\u0010\u0018\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u00022\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001c\u001a\u00020\u00022\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001dR\u001a\u0010\u0004\u001a\u00020\u00038\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010'\u001a\u00020$8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b%\u0010&R\u0014\u0010)\u001a\u00020$8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b(\u0010&¨\u0006+"}, d2 = {"LT6/m;", "LX6/a;", "LT6/m$a;", "LS6/a;", "library", "LQ6/d;", "libsBuilder", "<init>", "(LS6/a;LQ6/d;)V", "Landroid/content/Context;", "ctx", "", "authorWebsite", "Lza/G;", "C", "(Landroid/content/Context;Ljava/lang/String;)V", "libraryWebsite", "D", "E", "(Landroid/content/Context;LQ6/d;LS6/a;)V", "holder", "", "", "payloads", "t", "(LT6/m$a;Ljava/util/List;)V", "Landroid/view/View;", "v", "B", "(Landroid/view/View;)LT6/m$a;", "f", "LS6/a;", "A", "()LS6/a;", "g", "LQ6/d;", "", "getType", "()I", "type", "l", "layoutRes", "a", "aboutlibraries"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class m extends X6.a<a> {

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final Library library;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final Q6.d libsBuilder;

    /* JADX INFO: compiled from: LibraryItem.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u001d\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\"\u0010\r\u001a\u00020\u00068\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR$\u0010\u0015\u001a\u0004\u0018\u00010\u000e8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\"\u0010\u001d\u001a\u00020\u00168\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\"\u0010!\u001a\u00020\u00168\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u0018\u001a\u0004\b\u001f\u0010\u001a\"\u0004\b \u0010\u001cR\"\u0010&\u001a\u00020\u00028\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\t\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010\u0005R\"\u0010)\u001a\u00020\u00168\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0018\u001a\u0004\b'\u0010\u001a\"\u0004\b(\u0010\u001cR\"\u0010,\u001a\u00020\u00028\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b*\u0010\"\u001a\u0004\b*\u0010$\"\u0004\b+\u0010\u0005R\"\u0010/\u001a\u00020\u00168\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010\u0018\u001a\u0004\b-\u0010\u001a\"\u0004\b.\u0010\u001cR\"\u00102\u001a\u00020\u00168\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b'\u0010\u0018\u001a\u0004\b0\u0010\u001a\"\u0004\b1\u0010\u001c¨\u00063"}, d2 = {"LT6/m$a;", "Landroidx/recyclerview/widget/RecyclerView$F;", "Landroid/view/View;", "itemView", "<init>", "(Landroid/view/View;)V", "Lcom/google/android/material/card/MaterialCardView;", "a", "Lcom/google/android/material/card/MaterialCardView;", "e", "()Lcom/google/android/material/card/MaterialCardView;", "setCard$aboutlibraries", "(Lcom/google/android/material/card/MaterialCardView;)V", "card", "Landroid/content/res/ColorStateList;", "b", "Landroid/content/res/ColorStateList;", "f", "()Landroid/content/res/ColorStateList;", "n", "(Landroid/content/res/ColorStateList;)V", "defaultRippleColor", "Landroid/widget/TextView;", "c", "Landroid/widget/TextView;", "l", "()Landroid/widget/TextView;", "setLibraryName$aboutlibraries", "(Landroid/widget/TextView;)V", "libraryName", "d", "h", "setLibraryCreator$aboutlibraries", "libraryCreator", "Landroid/view/View;", "j", "()Landroid/view/View;", "setLibraryDescriptionDivider$aboutlibraries", "libraryDescriptionDivider", "i", "setLibraryDescription$aboutlibraries", "libraryDescription", "g", "setLibraryBottomDivider$aboutlibraries", "libraryBottomDivider", "m", "setLibraryVersion$aboutlibraries", "libraryVersion", "k", "setLibraryLicense$aboutlibraries", "libraryLicense", "aboutlibraries"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class a extends RecyclerView.F {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private MaterialCardView card;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private ColorStateList defaultRippleColor;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private TextView libraryName;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        private TextView libraryCreator;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        private View libraryDescriptionDivider;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        private TextView libraryDescription;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        private View libraryBottomDivider;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        private TextView libraryVersion;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        private TextView libraryLicense;

        /* JADX INFO: renamed from: T6.m$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: LibraryItem.kt */
        @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroid/content/res/TypedArray;", "it", "Lza/G;", "<anonymous>", "(Landroid/content/res/TypedArray;)V"}, k = 3, mv = {1, 5, 1})
        static final class C0036a extends v implements Ka.l<TypedArray, G> {
            final /* synthetic */ Context b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0036a(Context context) {
                super(1);
                this.b = context;
            }

            public final void a(TypedArray typedArray) {
                t.f(typedArray, "it");
                MaterialCardView card = a.this.getCard();
                int i = R$styleable.AboutLibraries_aboutLibrariesCardBackground;
                Context context = this.b;
                t.e(context, "ctx");
                int i2 = R$attr.aboutLibrariesCardBackground;
                Context context2 = this.b;
                t.e(context2, "ctx");
                card.setCardBackgroundColor(typedArray.getColor(i, U6.f.l(context, i2, U6.f.j(context2, R$color.about_libraries_card))));
                a aVar = a.this;
                aVar.n(aVar.getCard().getRippleColor());
                a.this.getLibraryName().setTextColor(typedArray.getColorStateList(R$styleable.AboutLibraries_aboutLibrariesOpenSourceTitle));
                a.this.getLibraryCreator().setTextColor(typedArray.getColorStateList(R$styleable.AboutLibraries_aboutLibrariesOpenSourceText));
                View libraryDescriptionDivider = a.this.getLibraryDescriptionDivider();
                int i3 = R$styleable.AboutLibraries_aboutLibrariesOpenSourceDivider;
                Context context3 = this.b;
                t.e(context3, "ctx");
                int i4 = R$attr.aboutLibrariesOpenSourceDivider;
                Context context4 = this.b;
                t.e(context4, "ctx");
                libraryDescriptionDivider.setBackgroundColor(typedArray.getColor(i3, U6.f.l(context3, i4, U6.f.j(context4, R$color.about_libraries_dividerLight_openSource))));
                a.this.getLibraryDescription().setTextColor(typedArray.getColorStateList(R$styleable.AboutLibraries_aboutLibrariesOpenSourceText));
                View libraryBottomDivider = a.this.getLibraryBottomDivider();
                int i9 = R$styleable.AboutLibraries_aboutLibrariesOpenSourceDivider;
                Context context5 = this.b;
                t.e(context5, "ctx");
                int i10 = R$attr.aboutLibrariesOpenSourceDivider;
                Context context6 = this.b;
                t.e(context6, "ctx");
                libraryBottomDivider.setBackgroundColor(typedArray.getColor(i9, U6.f.l(context5, i10, U6.f.j(context6, R$color.about_libraries_dividerLight_openSource))));
                a.this.getLibraryVersion().setTextColor(typedArray.getColorStateList(R$styleable.AboutLibraries_aboutLibrariesOpenSourceText));
                a.this.getLibraryLicense().setTextColor(typedArray.getColorStateList(R$styleable.AboutLibraries_aboutLibrariesOpenSourceText));
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                a((TypedArray) obj);
                return G.a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(View view) {
            super(view);
            t.f(view, "itemView");
            this.card = (MaterialCardView) view;
            View viewFindViewById = view.findViewById(R$id.libraryName);
            if (viewFindViewById == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.widget.TextView");
            }
            this.libraryName = (TextView) viewFindViewById;
            View viewFindViewById2 = view.findViewById(R$id.libraryCreator);
            if (viewFindViewById2 == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.widget.TextView");
            }
            this.libraryCreator = (TextView) viewFindViewById2;
            View viewFindViewById3 = view.findViewById(R$id.libraryDescriptionDivider);
            t.e(viewFindViewById3, "itemView.findViewById(R.…ibraryDescriptionDivider)");
            this.libraryDescriptionDivider = viewFindViewById3;
            View viewFindViewById4 = view.findViewById(R$id.libraryDescription);
            if (viewFindViewById4 == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.widget.TextView");
            }
            this.libraryDescription = (TextView) viewFindViewById4;
            View viewFindViewById5 = view.findViewById(R$id.libraryBottomDivider);
            t.e(viewFindViewById5, "itemView.findViewById(R.id.libraryBottomDivider)");
            this.libraryBottomDivider = viewFindViewById5;
            View viewFindViewById6 = view.findViewById(R$id.libraryVersion);
            if (viewFindViewById6 == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.widget.TextView");
            }
            this.libraryVersion = (TextView) viewFindViewById6;
            View viewFindViewById7 = view.findViewById(R$id.libraryLicense);
            if (viewFindViewById7 == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.widget.TextView");
            }
            this.libraryLicense = (TextView) viewFindViewById7;
            Context context = view.getContext();
            t.e(context, "ctx");
            U6.f.p(context, null, 0, 0, new C0036a(context), 7, null);
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final MaterialCardView getCard() {
            return this.card;
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final ColorStateList getDefaultRippleColor() {
            return this.defaultRippleColor;
        }

        /* JADX INFO: renamed from: g, reason: from getter */
        public final View getLibraryBottomDivider() {
            return this.libraryBottomDivider;
        }

        /* JADX INFO: renamed from: h, reason: from getter */
        public final TextView getLibraryCreator() {
            return this.libraryCreator;
        }

        /* JADX INFO: renamed from: i, reason: from getter */
        public final TextView getLibraryDescription() {
            return this.libraryDescription;
        }

        /* JADX INFO: renamed from: j, reason: from getter */
        public final View getLibraryDescriptionDivider() {
            return this.libraryDescriptionDivider;
        }

        /* JADX INFO: renamed from: k, reason: from getter */
        public final TextView getLibraryLicense() {
            return this.libraryLicense;
        }

        /* JADX INFO: renamed from: l, reason: from getter */
        public final TextView getLibraryName() {
            return this.libraryName;
        }

        /* JADX INFO: renamed from: m, reason: from getter */
        public final TextView getLibraryVersion() {
            return this.libraryVersion;
        }

        public final void n(ColorStateList colorStateList) {
            this.defaultRippleColor = colorStateList;
        }
    }

    public m(Library library, Q6.d dVar) {
        t.f(library, "library");
        t.f(dVar, "libsBuilder");
        this.library = library;
        this.libsBuilder = dVar;
    }

    private final void C(Context ctx, String authorWebsite) {
        try {
            ctx.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(authorWebsite)));
        } catch (Exception unused) {
        }
    }

    private final void D(Context ctx, String libraryWebsite) {
        try {
            ctx.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(libraryWebsite)));
        } catch (Exception unused) {
        }
    }

    private final void E(Context ctx, Q6.d libsBuilder, Library library) {
        License licenseP;
        String licenseDescription;
        String licenseDescription2;
        try {
            if (libsBuilder.getShowLicenseDialog() && (licenseP = library.p()) != null && (licenseDescription = licenseP.getLicenseDescription()) != null && licenseDescription.length() > 0) {
                androidx.appcompat.app.b.a aVar = new androidx.appcompat.app.b.a(ctx);
                License licenseP2 = library.p();
                String str = "";
                if (licenseP2 != null && (licenseDescription2 = licenseP2.getLicenseDescription()) != null) {
                    str = licenseDescription2;
                }
                aVar.d(l0.b.a(str, 0));
                aVar.create().show();
                return;
            }
            License licenseP3 = library.p();
            ctx.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(licenseP3 == null ? null : licenseP3.getLicenseWebsite())));
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void u(m mVar, Context context, View view) {
        t.f(mVar, "this$0");
        Q6.e.a.e();
        t.e(context, "ctx");
        mVar.C(context, mVar.getLibrary().getAuthorWebsite());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean v(m mVar, Context context, View view) {
        t.f(mVar, "this$0");
        Q6.e.a.e();
        t.e(context, "ctx");
        mVar.C(context, mVar.getLibrary().getAuthorWebsite());
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void w(m mVar, Context context, View view) {
        t.f(mVar, "this$0");
        Q6.e.a.e();
        t.e(context, "ctx");
        String libraryWebsite = mVar.getLibrary().getLibraryWebsite();
        if (libraryWebsite.length() <= 0) {
            libraryWebsite = null;
        }
        if (libraryWebsite == null) {
            libraryWebsite = mVar.getLibrary().getRepositoryLink();
        }
        mVar.D(context, libraryWebsite);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean x(m mVar, Context context, View view) {
        t.f(mVar, "this$0");
        Q6.e.a.e();
        t.e(context, "ctx");
        String libraryWebsite = mVar.getLibrary().getLibraryWebsite();
        if (libraryWebsite.length() <= 0) {
            libraryWebsite = null;
        }
        if (libraryWebsite == null) {
            libraryWebsite = mVar.getLibrary().getRepositoryLink();
        }
        mVar.D(context, libraryWebsite);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void y(m mVar, Context context, View view) {
        t.f(mVar, "this$0");
        Q6.e.a.e();
        t.e(context, "ctx");
        mVar.E(context, mVar.libsBuilder, mVar.getLibrary());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean z(m mVar, Context context, View view) {
        t.f(mVar, "this$0");
        Q6.e.a.e();
        t.e(context, "ctx");
        mVar.E(context, mVar.libsBuilder, mVar.getLibrary());
        return true;
    }

    /* JADX INFO: renamed from: A, reason: from getter */
    public final Library getLibrary() {
        return this.library;
    }

    @Override // X6.a
    /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
    public a m(View v) {
        t.f(v, "v");
        return new a(v);
    }

    @Override // V6.l
    public int getType() {
        return R$id.library_item_id;
    }

    @Override // X6.a
    public int l() {
        return R$layout.listitem_opensource;
    }

    @Override // X6.b, V6.l
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public void h(a holder, List<? extends Object> payloads) {
        License licenseP;
        String licenseName;
        License licenseP2;
        String licenseWebsite;
        License licenseP3;
        String licenseName2;
        t.f(holder, "holder");
        t.f(payloads, "payloads");
        super.h(holder, payloads);
        final Context context = ((RecyclerView.F) holder).itemView.getContext();
        holder.getLibraryName().setText(this.library.getLibraryName());
        holder.getLibraryCreator().setText(this.library.getAuthor());
        if (TextUtils.isEmpty(this.library.getLibraryDescription())) {
            holder.getLibraryDescription().setVisibility(8);
            holder.getLibraryDescriptionDivider().setVisibility(8);
        } else {
            holder.getLibraryDescription().setVisibility(0);
            holder.getLibraryDescriptionDivider().setVisibility(0);
            holder.getLibraryDescription().setText(l0.b.a(this.library.getLibraryDescription(), 0));
        }
        boolean z = this.libsBuilder.getShowVersion() || this.libsBuilder.getShowLicense();
        if ((this.library.getLibraryVersion().length() != 0 || (licenseP3 = this.library.p()) == null || (licenseName2 = licenseP3.getLicenseName()) == null || licenseName2.length() != 0) && z) {
            holder.getLibraryBottomDivider().setVisibility(0);
            holder.getLibraryVersion().setVisibility(0);
            holder.getLibraryLicense().setVisibility(0);
            if (this.library.getLibraryVersion().length() <= 0 || !this.libsBuilder.getShowVersion()) {
                holder.getLibraryVersion().setText("");
            } else {
                holder.getLibraryVersion().setText(this.library.getLibraryVersion());
            }
            if (this.library.p() == null || (licenseP = this.library.p()) == null || (licenseName = licenseP.getLicenseName()) == null || licenseName.length() <= 0 || !this.libsBuilder.getShowLicense()) {
                holder.getLibraryLicense().setText("");
            } else {
                TextView libraryLicense = holder.getLibraryLicense();
                License licenseP4 = this.library.p();
                libraryLicense.setText(licenseP4 == null ? null : licenseP4.getLicenseName());
            }
        } else {
            holder.getLibraryBottomDivider().setVisibility(8);
            holder.getLibraryVersion().setVisibility(8);
            holder.getLibraryLicense().setVisibility(8);
        }
        if (this.library.getAuthorWebsite().length() > 0) {
            holder.getLibraryCreator().setClickable(true);
            holder.getLibraryCreator().setOnClickListener(new View.OnClickListener() { // from class: T6.g
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    m.u(this.a, context, view);
                }
            });
            holder.getLibraryCreator().setOnLongClickListener(new View.OnLongClickListener() { // from class: T6.h
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view) {
                    return m.v(this.a, context, view);
                }
            });
        } else {
            holder.getLibraryCreator().setClickable(false);
            holder.getLibraryCreator().setOnTouchListener(null);
            holder.getLibraryCreator().setOnClickListener(null);
            holder.getLibraryCreator().setOnLongClickListener(null);
        }
        if (this.library.getLibraryWebsite().length() <= 0 && this.library.getRepositoryLink().length() <= 0) {
            holder.getCard().setClickable(false);
            holder.getCard().setRippleColor(ColorStateList.valueOf(0));
            holder.getCard().setOnTouchListener(null);
            holder.getCard().setOnClickListener(null);
            holder.getCard().setOnLongClickListener(null);
        } else {
            holder.getCard().setClickable(true);
            holder.getCard().setRippleColor(holder.getDefaultRippleColor());
            holder.getCard().setOnClickListener(new View.OnClickListener() { // from class: T6.i
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    m.w(this.a, context, view);
                }
            });
            holder.getCard().setOnLongClickListener(new View.OnLongClickListener() { // from class: T6.j
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view) {
                    return m.x(this.a, context, view);
                }
            });
        }
        if (this.library.p() == null || (((licenseP2 = this.library.p()) == null || (licenseWebsite = licenseP2.getLicenseWebsite()) == null || licenseWebsite.length() <= 0) && !this.libsBuilder.getShowLicenseDialog())) {
            holder.getLibraryLicense().setClickable(false);
            holder.getLibraryLicense().setOnTouchListener(null);
            holder.getLibraryLicense().setOnClickListener(null);
            holder.getLibraryLicense().setOnLongClickListener(null);
        } else {
            holder.getLibraryLicense().setClickable(true);
            holder.getLibraryLicense().setOnClickListener(new View.OnClickListener() { // from class: T6.k
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    m.y(this.a, context, view);
                }
            });
            holder.getLibraryLicense().setOnLongClickListener(new View.OnLongClickListener() { // from class: T6.l
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view) {
                    return m.z(this.a, context, view);
                }
            });
        }
        Q6.e.a.d();
    }
}
