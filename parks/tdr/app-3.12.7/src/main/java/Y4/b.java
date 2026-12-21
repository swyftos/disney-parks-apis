package Y4;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import com.google.android.material.R$dimen;
import com.google.android.material.R$plurals;
import com.google.android.material.R$string;
import com.google.android.material.R$style;
import com.google.android.material.R$styleable;
import com.google.android.material.internal.m;
import java.util.Locale;
import p151l5.d;

/* JADX INFO: compiled from: BadgeState.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f13622a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a f13623b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final float f13624c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final float f13625d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final float f13626e;

    b(Context context, int i10, int i11, int i12, a aVar) {
        a aVar2 = new a();
        this.f13623b = aVar2;
        aVar = aVar == null ? new a() : aVar;
        if (i10 != 0) {
            aVar.f13627a = i10;
        }
        TypedArray typedArrayA = a(context, aVar.f13627a, i11, i12);
        Resources resources = context.getResources();
        this.f13624c = typedArrayA.getDimensionPixelSize(R$styleable.Badge_badgeRadius, resources.getDimensionPixelSize(R$dimen.mtrl_badge_radius));
        this.f13626e = typedArrayA.getDimensionPixelSize(R$styleable.Badge_badgeWidePadding, resources.getDimensionPixelSize(R$dimen.mtrl_badge_long_text_horizontal_padding));
        this.f13625d = typedArrayA.getDimensionPixelSize(R$styleable.Badge_badgeWithTextRadius, resources.getDimensionPixelSize(R$dimen.mtrl_badge_with_text_radius));
        aVar2.f13630d = aVar.f13630d == -2 ? 255 : aVar.f13630d;
        aVar2.f13634h = aVar.f13634h == null ? context.getString(R$string.mtrl_badge_numberless_content_description) : aVar.f13634h;
        aVar2.f13635i = aVar.f13635i == 0 ? R$plurals.mtrl_badge_content_description : aVar.f13635i;
        aVar2.f13636j = aVar.f13636j == 0 ? R$string.mtrl_exceed_max_badge_number_content_description : aVar.f13636j;
        aVar2.f13638l = Boolean.valueOf(aVar.f13638l == null || aVar.f13638l.booleanValue());
        aVar2.f13632f = aVar.f13632f == -2 ? typedArrayA.getInt(R$styleable.Badge_maxCharacterCount, 4) : aVar.f13632f;
        if (aVar.f13631e != -2) {
            aVar2.f13631e = aVar.f13631e;
        } else if (typedArrayA.hasValue(R$styleable.Badge_number)) {
            aVar2.f13631e = typedArrayA.getInt(R$styleable.Badge_number, 0);
        } else {
            aVar2.f13631e = -1;
        }
        aVar2.f13628b = Integer.valueOf(aVar.f13628b == null ? t(context, typedArrayA, R$styleable.Badge_backgroundColor) : aVar.f13628b.intValue());
        if (aVar.f13629c != null) {
            aVar2.f13629c = aVar.f13629c;
        } else if (typedArrayA.hasValue(R$styleable.Badge_badgeTextColor)) {
            aVar2.f13629c = Integer.valueOf(t(context, typedArrayA, R$styleable.Badge_badgeTextColor));
        } else {
            aVar2.f13629c = Integer.valueOf(new d(context, R$style.TextAppearance_MaterialComponents_Badge).i().getDefaultColor());
        }
        aVar2.f13637k = Integer.valueOf(aVar.f13637k == null ? typedArrayA.getInt(R$styleable.Badge_badgeGravity, 8388661) : aVar.f13637k.intValue());
        aVar2.f13639m = Integer.valueOf(aVar.f13639m == null ? typedArrayA.getDimensionPixelOffset(R$styleable.Badge_horizontalOffset, 0) : aVar.f13639m.intValue());
        aVar2.f13640n = Integer.valueOf(aVar.f13639m == null ? typedArrayA.getDimensionPixelOffset(R$styleable.Badge_verticalOffset, 0) : aVar.f13640n.intValue());
        aVar2.f13641o = Integer.valueOf(aVar.f13641o == null ? typedArrayA.getDimensionPixelOffset(R$styleable.Badge_horizontalOffsetWithText, aVar2.f13639m.intValue()) : aVar.f13641o.intValue());
        aVar2.f13642p = Integer.valueOf(aVar.f13642p == null ? typedArrayA.getDimensionPixelOffset(R$styleable.Badge_verticalOffsetWithText, aVar2.f13640n.intValue()) : aVar.f13642p.intValue());
        aVar2.f13643q = Integer.valueOf(aVar.f13643q == null ? 0 : aVar.f13643q.intValue());
        aVar2.f13644r = Integer.valueOf(aVar.f13644r != null ? aVar.f13644r.intValue() : 0);
        typedArrayA.recycle();
        if (aVar.f13633g == null) {
            aVar2.f13633g = Locale.getDefault(Locale.Category.FORMAT);
        } else {
            aVar2.f13633g = aVar.f13633g;
        }
        this.f13622a = aVar;
    }

    private TypedArray a(Context context, int i10, int i11, int i12) {
        AttributeSet attributeSetA;
        int styleAttribute;
        if (i10 != 0) {
            attributeSetA = p072f5.a.a(context, i10, "badge");
            styleAttribute = attributeSetA.getStyleAttribute();
        } else {
            attributeSetA = null;
            styleAttribute = 0;
        }
        return m.h(context, attributeSetA, R$styleable.Badge, i11, styleAttribute == 0 ? i12 : styleAttribute, new int[0]);
    }

    private static int t(Context context, TypedArray typedArray, int i10) {
        return p151l5.c.a(context, typedArray, i10).getDefaultColor();
    }

    int b() {
        return this.f13623b.f13643q.intValue();
    }

    int c() {
        return this.f13623b.f13644r.intValue();
    }

    int d() {
        return this.f13623b.f13630d;
    }

    int e() {
        return this.f13623b.f13628b.intValue();
    }

    int f() {
        return this.f13623b.f13637k.intValue();
    }

    int g() {
        return this.f13623b.f13629c.intValue();
    }

    int h() {
        return this.f13623b.f13636j;
    }

    CharSequence i() {
        return this.f13623b.f13634h;
    }

    int j() {
        return this.f13623b.f13635i;
    }

    int k() {
        return this.f13623b.f13641o.intValue();
    }

    int l() {
        return this.f13623b.f13639m.intValue();
    }

    int m() {
        return this.f13623b.f13632f;
    }

    int n() {
        return this.f13623b.f13631e;
    }

    Locale o() {
        return this.f13623b.f13633g;
    }

    int p() {
        return this.f13623b.f13642p.intValue();
    }

    int q() {
        return this.f13623b.f13640n.intValue();
    }

    boolean r() {
        return this.f13623b.f13631e != -1;
    }

    boolean s() {
        return this.f13623b.f13638l.booleanValue();
    }

    void u(int i10) {
        this.f13622a.f13630d = i10;
        this.f13623b.f13630d = i10;
    }

    /* JADX INFO: compiled from: BadgeState.java */
    public static final class a implements Parcelable {
        public static final Parcelable.Creator<a> CREATOR = new C0154a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f13627a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Integer f13628b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Integer f13629c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f13630d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f13631e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f13632f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private Locale f13633g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private CharSequence f13634h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f13635i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private int f13636j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private Integer f13637k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private Boolean f13638l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private Integer f13639m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private Integer f13640n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private Integer f13641o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private Integer f13642p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private Integer f13643q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private Integer f13644r;

        /* JADX INFO: renamed from: Y4.b$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: BadgeState.java */
        class C0154a implements Parcelable.Creator<a> {
            C0154a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public a createFromParcel(Parcel parcel) {
                return new a(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public a[] newArray(int i10) {
                return new a[i10];
            }
        }

        public a() {
            this.f13630d = 255;
            this.f13631e = -2;
            this.f13632f = -2;
            this.f13638l = Boolean.TRUE;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            parcel.writeInt(this.f13627a);
            parcel.writeSerializable(this.f13628b);
            parcel.writeSerializable(this.f13629c);
            parcel.writeInt(this.f13630d);
            parcel.writeInt(this.f13631e);
            parcel.writeInt(this.f13632f);
            CharSequence charSequence = this.f13634h;
            parcel.writeString(charSequence == null ? null : charSequence.toString());
            parcel.writeInt(this.f13635i);
            parcel.writeSerializable(this.f13637k);
            parcel.writeSerializable(this.f13639m);
            parcel.writeSerializable(this.f13640n);
            parcel.writeSerializable(this.f13641o);
            parcel.writeSerializable(this.f13642p);
            parcel.writeSerializable(this.f13643q);
            parcel.writeSerializable(this.f13644r);
            parcel.writeSerializable(this.f13638l);
            parcel.writeSerializable(this.f13633g);
        }

        a(Parcel parcel) {
            this.f13630d = 255;
            this.f13631e = -2;
            this.f13632f = -2;
            this.f13638l = Boolean.TRUE;
            this.f13627a = parcel.readInt();
            this.f13628b = (Integer) parcel.readSerializable();
            this.f13629c = (Integer) parcel.readSerializable();
            this.f13630d = parcel.readInt();
            this.f13631e = parcel.readInt();
            this.f13632f = parcel.readInt();
            this.f13634h = parcel.readString();
            this.f13635i = parcel.readInt();
            this.f13637k = (Integer) parcel.readSerializable();
            this.f13639m = (Integer) parcel.readSerializable();
            this.f13640n = (Integer) parcel.readSerializable();
            this.f13641o = (Integer) parcel.readSerializable();
            this.f13642p = (Integer) parcel.readSerializable();
            this.f13643q = (Integer) parcel.readSerializable();
            this.f13644r = (Integer) parcel.readSerializable();
            this.f13638l = (Boolean) parcel.readSerializable();
            this.f13633g = (Locale) parcel.readSerializable();
        }
    }
}
