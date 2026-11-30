package com.disney.wdpro.support.util;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import com.baidu.platform.comapi.map.MapController;
import com.disney.wdpro.support.R;
import com.disney.wdpro.support.myplanservice.AnnualPassProductTypeConstants;
import com.networkbench.agent.impl.instrumentation.NBSBitmapFactoryInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@NBSInstrumented
public abstract class AnnualPassCardBackgroundType {
    private static final /* synthetic */ AnnualPassCardBackgroundType[] $VALUES = $values();
    public static final AnnualPassCardBackgroundType DEFAULT_PASS_BACKGROUND;
    public static final AnnualPassCardBackgroundType DIAMOND_PASS_BACKGROUND;
    public static final AnnualPassCardBackgroundType GOLD_PASS_BACKGROUND;
    public static final AnnualPassCardBackgroundType SILVER_PASS_BACKGROUND;
    private String passType;

    /* JADX INFO: renamed from: com.disney.wdpro.support.util.AnnualPassCardBackgroundType$1, reason: invalid class name */
    final enum AnonymousClass1 extends AnnualPassCardBackgroundType {
        private AnonymousClass1(String str, int i, String str2) {
            super(str, i, str2);
        }

        @Override // com.disney.wdpro.support.util.AnnualPassCardBackgroundType
        public void execute(AnnualPassCardBuilder annualPassCardBuilder) {
            AnnualPassCardBackgroundType.setPassCardBackgroundByType(annualPassCardBuilder, R.drawable.gold_pass_head_bg, R.drawable.gold_mickey_icon);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.support.util.AnnualPassCardBackgroundType$2, reason: invalid class name */
    final enum AnonymousClass2 extends AnnualPassCardBackgroundType {
        private AnonymousClass2(String str, int i, String str2) {
            super(str, i, str2);
        }

        @Override // com.disney.wdpro.support.util.AnnualPassCardBackgroundType
        public void execute(AnnualPassCardBuilder annualPassCardBuilder) {
            AnnualPassCardBackgroundType.setPassCardBackgroundByType(annualPassCardBuilder, R.drawable.silver_pass_head_bg, R.drawable.silver_mickey_icon);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.support.util.AnnualPassCardBackgroundType$3, reason: invalid class name */
    final enum AnonymousClass3 extends AnnualPassCardBackgroundType {
        private AnonymousClass3(String str, int i, String str2) {
            super(str, i, str2);
        }

        @Override // com.disney.wdpro.support.util.AnnualPassCardBackgroundType
        public void execute(AnnualPassCardBuilder annualPassCardBuilder) {
            AnnualPassCardBackgroundType.setPassCardBackgroundByType(annualPassCardBuilder, R.drawable.diamond_pass_head_bg, R.drawable.diamond_mickey_icon);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.support.util.AnnualPassCardBackgroundType$4, reason: invalid class name */
    final enum AnonymousClass4 extends AnnualPassCardBackgroundType {
        private AnonymousClass4(String str, int i, String str2) {
            super(str, i, str2);
        }

        @Override // com.disney.wdpro.support.util.AnnualPassCardBackgroundType
        public void execute(AnnualPassCardBuilder annualPassCardBuilder) {
            AnnualPassCardBackgroundType.setPassCardBackgroundByType(annualPassCardBuilder, R.drawable.default_pass_head_bg, R.drawable.gold_mickey_icon);
        }
    }

    private static /* synthetic */ AnnualPassCardBackgroundType[] $values() {
        return new AnnualPassCardBackgroundType[]{GOLD_PASS_BACKGROUND, SILVER_PASS_BACKGROUND, DIAMOND_PASS_BACKGROUND, DEFAULT_PASS_BACKGROUND};
    }

    static {
        GOLD_PASS_BACKGROUND = new AnonymousClass1("GOLD_PASS_BACKGROUND", 0, AnnualPassProductTypeConstants.GOLD_PASS_TYPE);
        SILVER_PASS_BACKGROUND = new AnonymousClass2("SILVER_PASS_BACKGROUND", 1, AnnualPassProductTypeConstants.SILVER_PASS_TYPE);
        DIAMOND_PASS_BACKGROUND = new AnonymousClass3("DIAMOND_PASS_BACKGROUND", 2, AnnualPassProductTypeConstants.DIAMOND_PASS_TYPE);
        DEFAULT_PASS_BACKGROUND = new AnonymousClass4("DEFAULT_PASS_BACKGROUND", 3, MapController.DEFAULT_LAYER_TAG);
    }

    private AnnualPassCardBackgroundType(String str, int i, String str2) {
        super(str, i);
        this.passType = str2;
    }

    private static Drawable getPassBackgroundDrawable(Context context, int i, int i2, int i3) {
        Bitmap bitmapCreateScaledBitmap;
        Drawable drawable = context.getDrawable(i);
        Bitmap bitmapDecodeResource = NBSBitmapFactoryInstrumentation.decodeResource(context.getResources(), i);
        if (bitmapDecodeResource != null) {
            if (bitmapDecodeResource.getWidth() == i2 && bitmapDecodeResource.getHeight() == i3) {
                bitmapCreateScaledBitmap = bitmapDecodeResource;
            } else {
                bitmapCreateScaledBitmap = (i2 <= 0 || i3 <= 0) ? null : Bitmap.createScaledBitmap(bitmapDecodeResource, i2, i3, true);
            }
            bitmapDecodeResource.recycle();
            if (bitmapCreateScaledBitmap != null) {
                return new BitmapDrawable(context.getResources(), bitmapCreateScaledBitmap);
            }
        }
        return drawable;
    }

    public static void setPassCardBackground(AnnualPassCardBuilder annualPassCardBuilder) {
        if (annualPassCardBuilder == null || annualPassCardBuilder.getContext() == null) {
            return;
        }
        String passType = annualPassCardBuilder.getPassType();
        if (passType == null) {
            DEFAULT_PASS_BACKGROUND.execute(annualPassCardBuilder);
            return;
        }
        for (AnnualPassCardBackgroundType annualPassCardBackgroundType : values()) {
            if (passType.equals(annualPassCardBackgroundType.getPassType())) {
                annualPassCardBackgroundType.execute(annualPassCardBuilder);
                return;
            }
        }
        DEFAULT_PASS_BACKGROUND.execute(annualPassCardBuilder);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void setPassCardBackgroundByType(AnnualPassCardBuilder annualPassCardBuilder, int i, int i2) {
        if (annualPassCardBuilder == null || annualPassCardBuilder.getContext() == null) {
            return;
        }
        Context context = annualPassCardBuilder.getContext();
        Drawable passBackgroundDrawable = getPassBackgroundDrawable(context, i, annualPassCardBuilder.getPassLayoutWidth(), annualPassCardBuilder.getPassLayoutHeight());
        if (annualPassCardBuilder.getPassBackgroundFrameLayout() != null) {
            annualPassCardBuilder.getPassBackgroundFrameLayout().setBackground(passBackgroundDrawable);
        }
        if (annualPassCardBuilder.getDisneyLogoImageView() != null) {
            annualPassCardBuilder.getDisneyLogoImageView().setImageDrawable(context.getDrawable(i2));
        }
    }

    public static AnnualPassCardBackgroundType valueOf(String str) {
        return (AnnualPassCardBackgroundType) Enum.valueOf(AnnualPassCardBackgroundType.class, str);
    }

    public static AnnualPassCardBackgroundType[] values() {
        return (AnnualPassCardBackgroundType[]) $VALUES.clone();
    }

    public abstract void execute(AnnualPassCardBuilder annualPassCardBuilder);

    public String getPassType() {
        return this.passType;
    }
}
