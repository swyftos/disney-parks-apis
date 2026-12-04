package Z4;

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
import p034m5.d;

/* JADX INFO: compiled from: BadgeState.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class b {
    private final a a;
    private final a b;
    final float c;
    final float d;
    final float e;

    b(Context context, int i, int i2, int i3, a aVar) {
        a aVar2 = new a();
        this.b = aVar2;
        aVar = aVar == null ? new a() : aVar;
        if (i != 0) {
            aVar.a = i;
        }
        TypedArray typedArrayA = a(context, aVar.a, i2, i3);
        Resources resources = context.getResources();
        this.c = typedArrayA.getDimensionPixelSize(R$styleable.Badge_badgeRadius, resources.getDimensionPixelSize(R$dimen.mtrl_badge_radius));
        this.e = typedArrayA.getDimensionPixelSize(R$styleable.Badge_badgeWidePadding, resources.getDimensionPixelSize(R$dimen.mtrl_badge_long_text_horizontal_padding));
        this.d = typedArrayA.getDimensionPixelSize(R$styleable.Badge_badgeWithTextRadius, resources.getDimensionPixelSize(R$dimen.mtrl_badge_with_text_radius));
        aVar2.d = aVar.d == -2 ? 255 : aVar.d;
        aVar2.h = aVar.h == null ? context.getString(R$string.mtrl_badge_numberless_content_description) : aVar.h;
        aVar2.i = aVar.i == 0 ? R$plurals.mtrl_badge_content_description : aVar.i;
        aVar2.j = aVar.j == 0 ? R$string.mtrl_exceed_max_badge_number_content_description : aVar.j;
        aVar2.l = Boolean.valueOf(aVar.l == null || aVar.l.booleanValue());
        aVar2.f = aVar.f == -2 ? typedArrayA.getInt(R$styleable.Badge_maxCharacterCount, 4) : aVar.f;
        if (aVar.e != -2) {
            aVar2.e = aVar.e;
        } else if (typedArrayA.hasValue(R$styleable.Badge_number)) {
            aVar2.e = typedArrayA.getInt(R$styleable.Badge_number, 0);
        } else {
            aVar2.e = -1;
        }
        aVar2.b = Integer.valueOf(aVar.b == null ? t(context, typedArrayA, R$styleable.Badge_backgroundColor) : aVar.b.intValue());
        if (aVar.c != null) {
            aVar2.c = aVar.c;
        } else if (typedArrayA.hasValue(R$styleable.Badge_badgeTextColor)) {
            aVar2.c = Integer.valueOf(t(context, typedArrayA, R$styleable.Badge_badgeTextColor));
        } else {
            aVar2.c = Integer.valueOf(new d(context, R$style.TextAppearance_MaterialComponents_Badge).i().getDefaultColor());
        }
        aVar2.k = Integer.valueOf(aVar.k == null ? typedArrayA.getInt(R$styleable.Badge_badgeGravity, 8388661) : aVar.k.intValue());
        aVar2.m = Integer.valueOf(aVar.m == null ? typedArrayA.getDimensionPixelOffset(R$styleable.Badge_horizontalOffset, 0) : aVar.m.intValue());
        aVar2.n = Integer.valueOf(aVar.m == null ? typedArrayA.getDimensionPixelOffset(R$styleable.Badge_verticalOffset, 0) : aVar.n.intValue());
        aVar2.o = Integer.valueOf(aVar.o == null ? typedArrayA.getDimensionPixelOffset(R$styleable.Badge_horizontalOffsetWithText, aVar2.m.intValue()) : aVar.o.intValue());
        aVar2.p = Integer.valueOf(aVar.p == null ? typedArrayA.getDimensionPixelOffset(R$styleable.Badge_verticalOffsetWithText, aVar2.n.intValue()) : aVar.p.intValue());
        aVar2.q = Integer.valueOf(aVar.q == null ? 0 : aVar.q.intValue());
        aVar2.r = Integer.valueOf(aVar.r != null ? aVar.r.intValue() : 0);
        typedArrayA.recycle();
        if (aVar.g == null) {
            aVar2.g = Locale.getDefault(Locale.Category.FORMAT);
        } else {
            aVar2.g = aVar.g;
        }
        this.a = aVar;
    }

    private TypedArray a(Context context, int i, int i2, int i3) {
        AttributeSet attributeSetA;
        int styleAttribute;
        if (i != 0) {
            attributeSetA = p016g5.a.a(context, i, "badge");
            styleAttribute = attributeSetA.getStyleAttribute();
        } else {
            attributeSetA = null;
            styleAttribute = 0;
        }
        return m.h(context, attributeSetA, R$styleable.Badge, i2, styleAttribute == 0 ? i3 : styleAttribute, new int[0]);
    }

    private static int t(Context context, TypedArray typedArray, int i) {
        return p034m5.c.a(context, typedArray, i).getDefaultColor();
    }

    int b() {
        return this.b.q.intValue();
    }

    int c() {
        return this.b.r.intValue();
    }

    int d() {
        return this.b.d;
    }

    int e() {
        return this.b.b.intValue();
    }

    int f() {
        return this.b.k.intValue();
    }

    int g() {
        return this.b.c.intValue();
    }

    int h() {
        return this.b.j;
    }

    CharSequence i() {
        return this.b.h;
    }

    int j() {
        return this.b.i;
    }

    int k() {
        return this.b.o.intValue();
    }

    int l() {
        return this.b.m.intValue();
    }

    int m() {
        return this.b.f;
    }

    int n() {
        return this.b.e;
    }

    Locale o() {
        return this.b.g;
    }

    int p() {
        return this.b.p.intValue();
    }

    int q() {
        return this.b.n.intValue();
    }

    boolean r() {
        return this.b.e != -1;
    }

    boolean s() {
        return this.b.l.booleanValue();
    }

    void u(int i) {
        this.a.d = i;
        this.b.d = i;
    }

    /* JADX INFO: compiled from: BadgeState.java */
    public static final class a implements Parcelable {
        public static final Parcelable.Creator<a> CREATOR = new C0044a();
        private int a;
        private Integer b;
        private Integer c;
        private int d;
        private int e;
        private int f;
        private Locale g;
        private CharSequence h;
        private int i;
        private int j;
        private Integer k;
        private Boolean l;
        private Integer m;
        private Integer n;
        private Integer o;
        private Integer p;
        private Integer q;
        private Integer r;

        /* JADX INFO: renamed from: Z4.b$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: BadgeState.java */
        class C0044a implements Parcelable.Creator<a> {
            C0044a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public a createFromParcel(Parcel parcel) {
                return new a(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public a[] newArray(int i) {
                return new a[i];
            }
        }

        public a() {
            this.d = 255;
            this.e = -2;
            this.f = -2;
            this.l = Boolean.TRUE;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(this.a);
            parcel.writeSerializable(this.b);
            parcel.writeSerializable(this.c);
            parcel.writeInt(this.d);
            parcel.writeInt(this.e);
            parcel.writeInt(this.f);
            CharSequence charSequence = this.h;
            parcel.writeString(charSequence == null ? null : charSequence.toString());
            parcel.writeInt(this.i);
            parcel.writeSerializable(this.k);
            parcel.writeSerializable(this.m);
            parcel.writeSerializable(this.n);
            parcel.writeSerializable(this.o);
            parcel.writeSerializable(this.p);
            parcel.writeSerializable(this.q);
            parcel.writeSerializable(this.r);
            parcel.writeSerializable(this.l);
            parcel.writeSerializable(this.g);
        }

        a(Parcel parcel) {
            this.d = 255;
            this.e = -2;
            this.f = -2;
            this.l = Boolean.TRUE;
            this.a = parcel.readInt();
            this.b = (Integer) parcel.readSerializable();
            this.c = (Integer) parcel.readSerializable();
            this.d = parcel.readInt();
            this.e = parcel.readInt();
            this.f = parcel.readInt();
            this.h = parcel.readString();
            this.i = parcel.readInt();
            this.k = (Integer) parcel.readSerializable();
            this.m = (Integer) parcel.readSerializable();
            this.n = (Integer) parcel.readSerializable();
            this.o = (Integer) parcel.readSerializable();
            this.p = (Integer) parcel.readSerializable();
            this.q = (Integer) parcel.readSerializable();
            this.r = (Integer) parcel.readSerializable();
            this.l = (Boolean) parcel.readSerializable();
            this.g = (Locale) parcel.readSerializable();
        }
    }
}
