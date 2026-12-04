package com.github.mmin18.widget;

import android.content.Context;
import android.graphics.Bitmap;
import android.renderscript.RSRuntimeException;
import androidx.renderscript.Allocation;
import androidx.renderscript.Element;
import androidx.renderscript.RenderScript;
import androidx.renderscript.ScriptIntrinsicBlur;

/* JADX INFO: compiled from: SupportLibraryBlurImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class e implements c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static Boolean f16639e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private RenderScript f16640a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ScriptIntrinsicBlur f16641b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Allocation f16642c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Allocation f16643d;

    static boolean d(Context context) {
        if (f16639e == null && context != null) {
            f16639e = Boolean.valueOf((context.getApplicationInfo().flags & 2) != 0);
        }
        return f16639e == Boolean.TRUE;
    }

    @Override // com.github.mmin18.widget.c
    public void a() {
        Allocation allocation = this.f16642c;
        if (allocation != null) {
            allocation.destroy();
            this.f16642c = null;
        }
        Allocation allocation2 = this.f16643d;
        if (allocation2 != null) {
            allocation2.destroy();
            this.f16643d = null;
        }
        ScriptIntrinsicBlur scriptIntrinsicBlur = this.f16641b;
        if (scriptIntrinsicBlur != null) {
            scriptIntrinsicBlur.destroy();
            this.f16641b = null;
        }
        RenderScript renderScript = this.f16640a;
        if (renderScript != null) {
            renderScript.destroy();
            this.f16640a = null;
        }
    }

    @Override // com.github.mmin18.widget.c
    public void b(Bitmap bitmap, Bitmap bitmap2) {
        this.f16642c.copyFrom(bitmap);
        this.f16641b.setInput(this.f16642c);
        this.f16641b.forEach(this.f16643d);
        this.f16643d.copyTo(bitmap2);
    }

    @Override // com.github.mmin18.widget.c
    public boolean c(Context context, Bitmap bitmap, float f5) {
        if (this.f16640a == null) {
            try {
                RenderScript renderScriptCreate = RenderScript.create(context);
                this.f16640a = renderScriptCreate;
                this.f16641b = ScriptIntrinsicBlur.create(renderScriptCreate, Element.U8_4(renderScriptCreate));
            } catch (RSRuntimeException e5) {
                if (d(context)) {
                    throw e5;
                }
                a();
                return false;
            }
        }
        this.f16641b.setRadius(f5);
        Allocation allocationCreateFromBitmap = Allocation.createFromBitmap(this.f16640a, bitmap, Allocation.MipmapControl.MIPMAP_NONE, 1);
        this.f16642c = allocationCreateFromBitmap;
        this.f16643d = Allocation.createTyped(this.f16640a, allocationCreateFromBitmap.getType());
        return true;
    }
}
