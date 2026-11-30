package com.google.android.material.badge;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import com.google.android.material.card.MaterialCardView;
import db0.c;
import db0.d;
import java.util.Locale;
import qa0.e;
import qa0.j;
import qa0.k;
import qa0.l;
import qa0.m;

/* JADX INFO: loaded from: classes30.dex */
public final class BadgeState {
    private final State a;
    private final State b;
    final float c;
    final float d;
    final float e;
    final float f;
    final float g;
    final float h;
    final int i;
    final int j;
    int k;
    int l;

    BadgeState(Context context, int i, int i2, int i3, State state) {
        State state2 = new State();
        this.b = state2;
        state = state == null ? new State() : state;
        if (i != 0) {
            state.a = i;
        }
        TypedArray typedArrayA = a(context, state.a, i2, i3);
        Resources resources = context.getResources();
        this.c = typedArrayA.getDimensionPixelSize(m.Badge_badgeRadius, -1);
        this.i = context.getResources().getDimensionPixelSize(e.mtrl_badge_horizontal_edge_offset);
        this.j = context.getResources().getDimensionPixelSize(e.mtrl_badge_text_horizontal_edge_offset);
        this.d = typedArrayA.getDimensionPixelSize(m.Badge_badgeWithTextRadius, -1);
        this.e = typedArrayA.getDimension(m.Badge_badgeWidth, resources.getDimension(e.m3_badge_size));
        this.g = typedArrayA.getDimension(m.Badge_badgeWithTextWidth, resources.getDimension(e.m3_badge_with_text_size));
        this.f = typedArrayA.getDimension(m.Badge_badgeHeight, resources.getDimension(e.m3_badge_size));
        this.h = typedArrayA.getDimension(m.Badge_badgeWithTextHeight, resources.getDimension(e.m3_badge_with_text_size));
        boolean z = true;
        this.k = typedArrayA.getInt(m.Badge_offsetAlignmentMode, 1);
        this.l = typedArrayA.getInt(m.Badge_badgeFixedEdge, 0);
        state2.i = state.i == -2 ? 255 : state.i;
        if (state.k != -2) {
            state2.k = state.k;
        } else if (typedArrayA.hasValue(m.Badge_number)) {
            state2.k = typedArrayA.getInt(m.Badge_number, 0);
        } else {
            state2.k = -1;
        }
        if (state.j != null) {
            state2.j = state.j;
        } else if (typedArrayA.hasValue(m.Badge_badgeText)) {
            state2.j = typedArrayA.getString(m.Badge_badgeText);
        }
        state2.o = state.o;
        state2.p = state.p == null ? context.getString(k.mtrl_badge_numberless_content_description) : state.p;
        state2.q = state.q == 0 ? j.mtrl_badge_content_description : state.q;
        state2.r = state.r == 0 ? k.mtrl_exceed_max_badge_number_content_description : state.r;
        if (state.t != null && !state.t.booleanValue()) {
            z = false;
        }
        state2.t = Boolean.valueOf(z);
        state2.l = state.l == -2 ? typedArrayA.getInt(m.Badge_maxCharacterCount, -2) : state.l;
        state2.m = state.m == -2 ? typedArrayA.getInt(m.Badge_maxNumber, -2) : state.m;
        state2.e = Integer.valueOf(state.e == null ? typedArrayA.getResourceId(m.Badge_badgeShapeAppearance, l.ShapeAppearance_M3_Sys_Shape_Corner_Full) : state.e.intValue());
        state2.f = Integer.valueOf(state.f == null ? typedArrayA.getResourceId(m.Badge_badgeShapeAppearanceOverlay, 0) : state.f.intValue());
        state2.g = Integer.valueOf(state.g == null ? typedArrayA.getResourceId(m.Badge_badgeWithTextShapeAppearance, l.ShapeAppearance_M3_Sys_Shape_Corner_Full) : state.g.intValue());
        state2.h = Integer.valueOf(state.h == null ? typedArrayA.getResourceId(m.Badge_badgeWithTextShapeAppearanceOverlay, 0) : state.h.intValue());
        state2.b = Integer.valueOf(state.b == null ? G(context, typedArrayA, m.Badge_backgroundColor) : state.b.intValue());
        state2.d = Integer.valueOf(state.d == null ? typedArrayA.getResourceId(m.Badge_badgeTextAppearance, l.TextAppearance_MaterialComponents_Badge) : state.d.intValue());
        if (state.c != null) {
            state2.c = state.c;
        } else if (typedArrayA.hasValue(m.Badge_badgeTextColor)) {
            state2.c = Integer.valueOf(G(context, typedArrayA, m.Badge_badgeTextColor));
        } else {
            state2.c = Integer.valueOf(new d(context, state2.d.intValue()).j().getDefaultColor());
        }
        state2.s = Integer.valueOf(state.s == null ? typedArrayA.getInt(m.Badge_badgeGravity, MaterialCardView.CHECKED_ICON_GRAVITY_TOP_END) : state.s.intValue());
        state2.u = Integer.valueOf(state.u == null ? typedArrayA.getDimensionPixelSize(m.Badge_badgeWidePadding, resources.getDimensionPixelSize(e.mtrl_badge_long_text_horizontal_padding)) : state.u.intValue());
        state2.v = Integer.valueOf(state.v == null ? typedArrayA.getDimensionPixelSize(m.Badge_badgeVerticalPadding, resources.getDimensionPixelSize(e.m3_badge_with_text_vertical_padding)) : state.v.intValue());
        state2.w = Integer.valueOf(state.w == null ? typedArrayA.getDimensionPixelOffset(m.Badge_horizontalOffset, 0) : state.w.intValue());
        state2.x = Integer.valueOf(state.x == null ? typedArrayA.getDimensionPixelOffset(m.Badge_verticalOffset, 0) : state.x.intValue());
        state2.y = Integer.valueOf(state.y == null ? typedArrayA.getDimensionPixelOffset(m.Badge_horizontalOffsetWithText, state2.w.intValue()) : state.y.intValue());
        state2.z = Integer.valueOf(state.z == null ? typedArrayA.getDimensionPixelOffset(m.Badge_verticalOffsetWithText, state2.x.intValue()) : state.z.intValue());
        state2.C = Integer.valueOf(state.C == null ? typedArrayA.getDimensionPixelOffset(m.Badge_largeFontVerticalOffsetAdjustment, 0) : state.C.intValue());
        state2.A = Integer.valueOf(state.A == null ? 0 : state.A.intValue());
        state2.B = Integer.valueOf(state.B == null ? 0 : state.B.intValue());
        state2.D = Boolean.valueOf(state.D == null ? typedArrayA.getBoolean(m.Badge_autoAdjustToWithinGrandparentBounds, false) : state.D.booleanValue());
        typedArrayA.recycle();
        if (state.n == null) {
            state2.n = Locale.getDefault(Locale.Category.FORMAT);
        } else {
            state2.n = state.n;
        }
        this.a = state;
    }

    private static int G(Context context, TypedArray typedArray, int i) {
        return c.a(context, typedArray, i).getDefaultColor();
    }

    private TypedArray a(Context context, int i, int i2, int i3) {
        AttributeSet attributeSetI;
        int styleAttribute;
        if (i != 0) {
            attributeSetI = com.google.android.material.drawable.a.i(context, i, "badge");
            styleAttribute = attributeSetI.getStyleAttribute();
        } else {
            attributeSetI = null;
            styleAttribute = 0;
        }
        return com.google.android.material.internal.l.i(context, attributeSetI, m.Badge, i2, styleAttribute == 0 ? i3 : styleAttribute, new int[0]);
    }

    int A() {
        return this.b.z.intValue();
    }

    int B() {
        return this.b.x.intValue();
    }

    boolean C() {
        return this.b.k != -1;
    }

    boolean D() {
        return this.b.j != null;
    }

    @Deprecated
    boolean E() {
        return this.b.D.booleanValue();
    }

    boolean F() {
        return this.b.t.booleanValue();
    }

    void H(int i) {
        this.a.i = i;
        this.b.i = i;
    }

    int b() {
        return this.b.A.intValue();
    }

    int c() {
        return this.b.B.intValue();
    }

    int d() {
        return this.b.i;
    }

    int e() {
        return this.b.b.intValue();
    }

    int f() {
        return this.b.s.intValue();
    }

    int g() {
        return this.b.u.intValue();
    }

    int h() {
        return this.b.f.intValue();
    }

    int i() {
        return this.b.e.intValue();
    }

    int j() {
        return this.b.c.intValue();
    }

    int k() {
        return this.b.v.intValue();
    }

    int l() {
        return this.b.h.intValue();
    }

    int m() {
        return this.b.g.intValue();
    }

    int n() {
        return this.b.r;
    }

    CharSequence o() {
        return this.b.o;
    }

    CharSequence p() {
        return this.b.p;
    }

    int q() {
        return this.b.q;
    }

    int r() {
        return this.b.y.intValue();
    }

    int s() {
        return this.b.w.intValue();
    }

    int t() {
        return this.b.C.intValue();
    }

    int u() {
        return this.b.l;
    }

    int v() {
        return this.b.m;
    }

    int w() {
        return this.b.k;
    }

    Locale x() {
        return this.b.n;
    }

    String y() {
        return this.b.j;
    }

    int z() {
        return this.b.d.intValue();
    }

    public static final class State implements Parcelable {
        public static final Parcelable.Creator<State> CREATOR = new a();
        private Integer A;
        private Integer B;
        private Integer C;
        private Boolean D;
        private Integer E;
        private int a;
        private Integer b;
        private Integer c;
        private Integer d;
        private Integer e;
        private Integer f;
        private Integer g;
        private Integer h;
        private int i;
        private String j;
        private int k;
        private int l;
        private int m;
        private Locale n;
        private CharSequence o;
        private CharSequence p;
        private int q;
        private int r;
        private Integer s;
        private Boolean t;
        private Integer u;
        private Integer v;
        private Integer w;
        private Integer x;
        private Integer y;
        private Integer z;

        class a implements Parcelable.Creator<State> {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public State createFromParcel(Parcel parcel) {
                return new State(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public State[] newArray(int i) {
                return new State[i];
            }
        }

        public State() {
            this.i = 255;
            this.k = -2;
            this.l = -2;
            this.m = -2;
            this.t = Boolean.TRUE;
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
            parcel.writeSerializable(this.d);
            parcel.writeSerializable(this.e);
            parcel.writeSerializable(this.f);
            parcel.writeSerializable(this.g);
            parcel.writeSerializable(this.h);
            parcel.writeInt(this.i);
            parcel.writeString(this.j);
            parcel.writeInt(this.k);
            parcel.writeInt(this.l);
            parcel.writeInt(this.m);
            CharSequence charSequence = this.o;
            parcel.writeString(charSequence != null ? charSequence.toString() : null);
            CharSequence charSequence2 = this.p;
            parcel.writeString(charSequence2 != null ? charSequence2.toString() : null);
            parcel.writeInt(this.q);
            parcel.writeSerializable(this.s);
            parcel.writeSerializable(this.u);
            parcel.writeSerializable(this.v);
            parcel.writeSerializable(this.w);
            parcel.writeSerializable(this.x);
            parcel.writeSerializable(this.y);
            parcel.writeSerializable(this.z);
            parcel.writeSerializable(this.C);
            parcel.writeSerializable(this.A);
            parcel.writeSerializable(this.B);
            parcel.writeSerializable(this.t);
            parcel.writeSerializable(this.n);
            parcel.writeSerializable(this.D);
            parcel.writeSerializable(this.E);
        }

        State(Parcel parcel) {
            this.i = 255;
            this.k = -2;
            this.l = -2;
            this.m = -2;
            this.t = Boolean.TRUE;
            this.a = parcel.readInt();
            this.b = (Integer) parcel.readSerializable();
            this.c = (Integer) parcel.readSerializable();
            this.d = (Integer) parcel.readSerializable();
            this.e = (Integer) parcel.readSerializable();
            this.f = (Integer) parcel.readSerializable();
            this.g = (Integer) parcel.readSerializable();
            this.h = (Integer) parcel.readSerializable();
            this.i = parcel.readInt();
            this.j = parcel.readString();
            this.k = parcel.readInt();
            this.l = parcel.readInt();
            this.m = parcel.readInt();
            this.o = parcel.readString();
            this.p = parcel.readString();
            this.q = parcel.readInt();
            this.s = (Integer) parcel.readSerializable();
            this.u = (Integer) parcel.readSerializable();
            this.v = (Integer) parcel.readSerializable();
            this.w = (Integer) parcel.readSerializable();
            this.x = (Integer) parcel.readSerializable();
            this.y = (Integer) parcel.readSerializable();
            this.z = (Integer) parcel.readSerializable();
            this.C = (Integer) parcel.readSerializable();
            this.A = (Integer) parcel.readSerializable();
            this.B = (Integer) parcel.readSerializable();
            this.t = (Boolean) parcel.readSerializable();
            this.n = (Locale) parcel.readSerializable();
            this.D = (Boolean) parcel.readSerializable();
            this.E = (Integer) parcel.readSerializable();
        }
    }
}
