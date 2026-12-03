package com.github.mmin18.widget;

import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Bitmap;
import android.renderscript.Allocation;
import android.renderscript.Element;
import android.renderscript.RSRuntimeException;
import android.renderscript.RenderScript;
import android.renderscript.ScriptIntrinsicBlur;

/* JADX INFO: compiled from: AndroidStockBlurImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
@TargetApi(17)
public class a implements c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static Boolean f16629e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private RenderScript f16630a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ScriptIntrinsicBlur f16631b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Allocation f16632c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Allocation f16633d;

    static boolean d(Context context) {
        if (f16629e == null && context != null) {
            f16629e = Boolean.valueOf((context.getApplicationInfo().flags & 2) != 0);
        }
        return f16629e == Boolean.TRUE;
    }

    @Override // com.github.mmin18.widget.c
    public void a() {
        Allocation allocation = this.f16632c;
        if (allocation != null) {
            allocation.destroy();
            this.f16632c = null;
        }
        Allocation allocation2 = this.f16633d;
        if (allocation2 != null) {
            allocation2.destroy();
            this.f16633d = null;
        }
        ScriptIntrinsicBlur scriptIntrinsicBlur = this.f16631b;
        if (scriptIntrinsicBlur != null) {
            scriptIntrinsicBlur.destroy();
            this.f16631b = null;
        }
        RenderScript renderScript = this.f16630a;
        if (renderScript != null) {
            renderScript.destroy();
            this.f16630a = null;
        }
    }

    @Override // com.github.mmin18.widget.c
    public void b(Bitmap bitmap, Bitmap bitmap2) {
        this.f16632c.copyFrom(bitmap);
        this.f16631b.setInput(this.f16632c);
        this.f16631b.forEach(this.f16633d);
        this.f16633d.copyTo(bitmap2);
    }

    @Override // com.github.mmin18.widget.c
    public boolean c(Context context, Bitmap bitmap, float f5) {
        if (this.f16630a == null) {
            try {
                RenderScript renderScriptCreate = RenderScript.create(context);
                this.f16630a = renderScriptCreate;
                this.f16631b = ScriptIntrinsicBlur.create(renderScriptCreate, Element.U8_4(renderScriptCreate));
            } catch (RSRuntimeException e5) {
                if (d(context)) {
                    throw e5;
                }
                a();
                return false;
            }
        }
        this.f16631b.setRadius(f5);
        Allocation allocationCreateFromBitmap = Allocation.createFromBitmap(this.f16630a, bitmap, Allocation.MipmapControl.MIPMAP_NONE, 1);
        this.f16632c = allocationCreateFromBitmap;
        this.f16633d = Allocation.createTyped(this.f16630a, allocationCreateFromBitmap.getType());
        return true;
    }
}
