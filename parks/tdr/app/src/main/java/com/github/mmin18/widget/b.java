package com.github.mmin18.widget;

import android.content.Context;
import android.graphics.Bitmap;
import android.renderscript.RSRuntimeException;
import androidx.renderscript.Allocation;
import androidx.renderscript.Element;
import androidx.renderscript.RenderScript;
import androidx.renderscript.ScriptIntrinsicBlur;

/* JADX INFO: compiled from: AndroidXBlurImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class b implements c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static Boolean f16634e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private RenderScript f16635a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ScriptIntrinsicBlur f16636b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Allocation f16637c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Allocation f16638d;

    static boolean d(Context context) {
        if (f16634e == null && context != null) {
            f16634e = Boolean.valueOf((context.getApplicationInfo().flags & 2) != 0);
        }
        return f16634e == Boolean.TRUE;
    }

    @Override // com.github.mmin18.widget.c
    public void a() {
        Allocation allocation = this.f16637c;
        if (allocation != null) {
            allocation.destroy();
            this.f16637c = null;
        }
        Allocation allocation2 = this.f16638d;
        if (allocation2 != null) {
            allocation2.destroy();
            this.f16638d = null;
        }
        ScriptIntrinsicBlur scriptIntrinsicBlur = this.f16636b;
        if (scriptIntrinsicBlur != null) {
            scriptIntrinsicBlur.destroy();
            this.f16636b = null;
        }
        RenderScript renderScript = this.f16635a;
        if (renderScript != null) {
            renderScript.destroy();
            this.f16635a = null;
        }
    }

    @Override // com.github.mmin18.widget.c
    public void b(Bitmap bitmap, Bitmap bitmap2) {
        this.f16637c.copyFrom(bitmap);
        this.f16636b.setInput(this.f16637c);
        this.f16636b.forEach(this.f16638d);
        this.f16638d.copyTo(bitmap2);
    }

    @Override // com.github.mmin18.widget.c
    public boolean c(Context context, Bitmap bitmap, float f5) {
        if (this.f16635a == null) {
            try {
                RenderScript renderScriptCreate = RenderScript.create(context);
                this.f16635a = renderScriptCreate;
                this.f16636b = ScriptIntrinsicBlur.create(renderScriptCreate, Element.U8_4(renderScriptCreate));
            } catch (RSRuntimeException e5) {
                if (d(context)) {
                    throw e5;
                }
                a();
                return false;
            }
        }
        this.f16636b.setRadius(f5);
        Allocation allocationCreateFromBitmap = Allocation.createFromBitmap(this.f16635a, bitmap, Allocation.MipmapControl.MIPMAP_NONE, 1);
        this.f16637c = allocationCreateFromBitmap;
        this.f16638d = Allocation.createTyped(this.f16635a, allocationCreateFromBitmap.getType());
        return true;
    }
}
