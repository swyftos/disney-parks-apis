package com.contentsquare.proto.sessionreplay.v1;

import androidx.recyclerview.widget.RecyclerView;
import androidx.security.crypto.MasterKey;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.l1;
import com.google.protobuf.y1;

/* JADX INFO: loaded from: classes13.dex */
public final class SessionRecordingV1$ViewStyle extends GeneratedMessageLite<SessionRecordingV1$ViewStyle, a> implements l1 {
    public static final int ALPHA_FIELD_NUMBER = 9;
    public static final int BACKGROUND_COLOR_HEX_FIELD_NUMBER = 8;
    public static final int BITMAP_FIELD_NUMBER = 13;
    public static final int BITMAP_HASH_FIELD_NUMBER = 14;
    public static final int CLIP_CHILDREN_FIELD_NUMBER = 12;
    public static final int CONTENT_OFFSET_X_FIELD_NUMBER = 10;
    public static final int CONTENT_OFFSET_Y_FIELD_NUMBER = 11;
    public static final int CORNER_RADIUS_FIELD_NUMBER = 5;
    private static final SessionRecordingV1$ViewStyle DEFAULT_INSTANCE;
    public static final int HEIGHT_FIELD_NUMBER = 4;
    public static final int HTML_TEXT_FIELD_NUMBER = 17;
    public static final int INTERACTION_ENABLED_FIELD_NUMBER = 21;
    public static final int IS_BLUR_FIELD_NUMBER = 19;
    public static final int IS_VISIBLE_FIELD_NUMBER = 7;
    public static final int KEYBOARD_TYPE_FIELD_NUMBER = 18;
    private static volatile y1<SessionRecordingV1$ViewStyle> PARSER = null;
    public static final int PLACEHOLDER_FIELD_NUMBER = 15;
    public static final int SERIALIZED_TEXT_FIELD_NUMBER = 22;
    public static final int SHADOW_FIELD_NUMBER = 6;
    public static final int TEXT_FIELD_NUMBER = 16;
    public static final int WIDTH_FIELD_NUMBER = 3;
    public static final int X_FIELD_NUMBER = 1;
    public static final int Y_FIELD_NUMBER = 2;
    public static final int Z_FIELD_NUMBER = 20;
    private float alpha_;
    private int bitField0_;
    private boolean clipChildren_;
    private int contentOffsetX_;
    private int contentOffsetY_;
    private float cornerRadius_;
    private int height_;
    private SessionRecordingV1$ViewHtmlText htmlText_;
    private boolean interactionEnabled_;
    private boolean isBlur_;
    private boolean isVisible_;
    private int placeholder_;
    private SessionRecordingV1$ViewHtmlText serializedText_;
    private SessionRecordingV1$ViewShadow shadow_;
    private SessionRecordingV1$ViewText text_;
    private int width_;
    private int x_;
    private int y_;
    private float z_;
    private String backgroundColorHex_ = ResidentOffersDataFactory.EMPTY_STRING;
    private com.google.protobuf.j bitmap_ = com.google.protobuf.j.b;
    private String bitmapHash_ = ResidentOffersDataFactory.EMPTY_STRING;
    private String keyboardType_ = ResidentOffersDataFactory.EMPTY_STRING;

    public static final class a extends GeneratedMessageLite.a<SessionRecordingV1$ViewStyle, a> implements l1 {
        public a A(boolean z) {
            i();
            ((SessionRecordingV1$ViewStyle) ((GeneratedMessageLite.a) this).b).s(z);
            return this;
        }

        public a B(int i) {
            i();
            ((SessionRecordingV1$ViewStyle) ((GeneratedMessageLite.a) this).b).t(i);
            return this;
        }

        public a C(int i) {
            i();
            ((SessionRecordingV1$ViewStyle) ((GeneratedMessageLite.a) this).b).u(i);
            return this;
        }

        public a D(int i) {
            i();
            ((SessionRecordingV1$ViewStyle) ((GeneratedMessageLite.a) this).b).v(i);
            return this;
        }

        public a u(float f) {
            i();
            ((SessionRecordingV1$ViewStyle) ((GeneratedMessageLite.a) this).b).m(f);
            return this;
        }

        public a v(String str) {
            i();
            ((SessionRecordingV1$ViewStyle) ((GeneratedMessageLite.a) this).b).n(str);
            return this;
        }

        public a w(com.google.protobuf.j jVar) {
            i();
            ((SessionRecordingV1$ViewStyle) ((GeneratedMessageLite.a) this).b).o(jVar);
            return this;
        }

        public a x(String str) {
            i();
            ((SessionRecordingV1$ViewStyle) ((GeneratedMessageLite.a) this).b).p(str);
            return this;
        }

        public a y(boolean z) {
            i();
            ((SessionRecordingV1$ViewStyle) ((GeneratedMessageLite.a) this).b).q(z);
            return this;
        }

        public a z(int i) {
            i();
            ((SessionRecordingV1$ViewStyle) ((GeneratedMessageLite.a) this).b).r(i);
            return this;
        }

        private a() {
            super(SessionRecordingV1$ViewStyle.DEFAULT_INSTANCE);
        }
    }

    static {
        SessionRecordingV1$ViewStyle sessionRecordingV1$ViewStyle = new SessionRecordingV1$ViewStyle();
        DEFAULT_INSTANCE = sessionRecordingV1$ViewStyle;
        GeneratedMessageLite.registerDefaultInstance(SessionRecordingV1$ViewStyle.class, sessionRecordingV1$ViewStyle);
    }

    private SessionRecordingV1$ViewStyle() {
    }

    public static a l() {
        return (a) DEFAULT_INSTANCE.createBuilder();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m(float f) {
        this.bitField0_ |= MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE;
        this.alpha_ = f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void n(String str) {
        str.getClass();
        this.bitField0_ |= 128;
        this.backgroundColorHex_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void o(com.google.protobuf.j jVar) {
        jVar.getClass();
        this.bitField0_ |= RecyclerView.n.FLAG_APPEARED_IN_PRE_LAYOUT;
        this.bitmap_ = jVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void p(String str) {
        str.getClass();
        this.bitField0_ |= 8192;
        this.bitmapHash_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void q(boolean z) {
        this.bitField0_ |= RecyclerView.n.FLAG_MOVED;
        this.clipChildren_ = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void r(int i) {
        this.bitField0_ |= 8;
        this.height_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void s(boolean z) {
        this.bitField0_ |= 64;
        this.isVisible_ = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void t(int i) {
        this.bitField0_ |= 4;
        this.width_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void u(int i) {
        this.bitField0_ |= 1;
        this.x_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void v(int i) {
        this.bitField0_ |= 2;
        this.y_ = i;
    }

    public final Object dynamicMethod(GeneratedMessageLite.e eVar, Object obj, Object obj2) {
        GeneratedMessageLite.b bVar;
        switch (x.a[eVar.ordinal()]) {
            case 1:
                return new SessionRecordingV1$ViewStyle();
            case 2:
                return new a();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0016\u0000\u0001\u0001\u0016\u0016\u0000\u0000\u0000\u0001ဏ\u0000\u0002ဏ\u0001\u0003ဋ\u0002\u0004ဋ\u0003\u0005ခ\u0004\u0006ဉ\u0005\u0007ဇ\u0006\bለ\u0007\tခ\b\nဏ\t\u000bဏ\n\fဇ\u000b\rည\f\u000eለ\r\u000fဌ\u000e\u0010ဉ\u000f\u0011ဉ\u0010\u0012ለ\u0011\u0013ဇ\u0012\u0014ခ\u0013\u0015\u0007\u0016ဉ\u0014", new Object[]{"bitField0_", "x_", "y_", "width_", "height_", "cornerRadius_", "shadow_", "isVisible_", "backgroundColorHex_", "alpha_", "contentOffsetX_", "contentOffsetY_", "clipChildren_", "bitmap_", "bitmapHash_", "placeholder_", "text_", "htmlText_", "keyboardType_", "isBlur_", "z_", "interactionEnabled_", "serializedText_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y1<SessionRecordingV1$ViewStyle> y1Var = PARSER;
                if (y1Var != null) {
                    return y1Var;
                }
                synchronized (SessionRecordingV1$ViewStyle.class) {
                    try {
                        bVar = PARSER;
                        if (bVar == null) {
                            bVar = new GeneratedMessageLite.b(DEFAULT_INSTANCE);
                            PARSER = bVar;
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                    break;
                }
                return bVar;
            case 6:
                return (byte) 1;
            case 7:
                return null;
            default:
                throw new UnsupportedOperationException();
        }
    }
}
