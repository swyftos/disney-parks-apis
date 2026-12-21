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
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
@TargetApi(17)
public class a implements c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static Boolean f26107e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private RenderScript f26108a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ScriptIntrinsicBlur f26109b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Allocation f26110c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Allocation f26111d;

    static boolean d(Context context) {
        if (f26107e == null && context != null) {
            f26107e = Boolean.valueOf((context.getApplicationInfo().flags & 2) != 0);
        }
        return f26107e == Boolean.TRUE;
    }

    @Override // com.github.mmin18.widget.c
    public void a() {
        Allocation allocation = this.f26110c;
        if (allocation != null) {
            allocation.destroy();
            this.f26110c = null;
        }
        Allocation allocation2 = this.f26111d;
        if (allocation2 != null) {
            allocation2.destroy();
            this.f26111d = null;
        }
        ScriptIntrinsicBlur scriptIntrinsicBlur = this.f26109b;
        if (scriptIntrinsicBlur != null) {
            scriptIntrinsicBlur.destroy();
            this.f26109b = null;
        }
        RenderScript renderScript = this.f26108a;
        if (renderScript != null) {
            renderScript.destroy();
            this.f26108a = null;
        }
    }

    @Override // com.github.mmin18.widget.c
    public void b(Bitmap bitmap, Bitmap bitmap2) {
        this.f26110c.copyFrom(bitmap);
        this.f26109b.setInput(this.f26110c);
        this.f26109b.forEach(this.f26111d);
        this.f26111d.copyTo(bitmap2);
    }

    @Override // com.github.mmin18.widget.c
    public boolean c(Context context, Bitmap bitmap, float f10) {
        if (this.f26108a == null) {
            try {
                RenderScript renderScriptCreate = RenderScript.create(context);
                this.f26108a = renderScriptCreate;
                this.f26109b = ScriptIntrinsicBlur.create(renderScriptCreate, Element.U8_4(renderScriptCreate));
            } catch (RSRuntimeException e10) {
                if (d(context)) {
                    throw e10;
                }
                a();
                return false;
            }
        }
        this.f26109b.setRadius(f10);
        Allocation allocationCreateFromBitmap = Allocation.createFromBitmap(this.f26108a, bitmap, Allocation.MipmapControl.MIPMAP_NONE, 1);
        this.f26110c = allocationCreateFromBitmap;
        this.f26111d = Allocation.createTyped(this.f26108a, allocationCreateFromBitmap.getType());
        return true;
    }
}
