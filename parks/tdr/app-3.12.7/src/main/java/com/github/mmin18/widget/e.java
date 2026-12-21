package com.github.mmin18.widget;

import android.content.Context;
import android.graphics.Bitmap;
import android.renderscript.RSRuntimeException;
import androidx.renderscript.Allocation;
import androidx.renderscript.Element;
import androidx.renderscript.RenderScript;
import androidx.renderscript.ScriptIntrinsicBlur;

/* JADX INFO: compiled from: SupportLibraryBlurImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class e implements c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static Boolean f26117e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private RenderScript f26118a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ScriptIntrinsicBlur f26119b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Allocation f26120c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Allocation f26121d;

    static boolean d(Context context) {
        if (f26117e == null && context != null) {
            f26117e = Boolean.valueOf((context.getApplicationInfo().flags & 2) != 0);
        }
        return f26117e == Boolean.TRUE;
    }

    @Override // com.github.mmin18.widget.c
    public void a() {
        Allocation allocation = this.f26120c;
        if (allocation != null) {
            allocation.destroy();
            this.f26120c = null;
        }
        Allocation allocation2 = this.f26121d;
        if (allocation2 != null) {
            allocation2.destroy();
            this.f26121d = null;
        }
        ScriptIntrinsicBlur scriptIntrinsicBlur = this.f26119b;
        if (scriptIntrinsicBlur != null) {
            scriptIntrinsicBlur.destroy();
            this.f26119b = null;
        }
        RenderScript renderScript = this.f26118a;
        if (renderScript != null) {
            renderScript.destroy();
            this.f26118a = null;
        }
    }

    @Override // com.github.mmin18.widget.c
    public void b(Bitmap bitmap, Bitmap bitmap2) {
        this.f26120c.copyFrom(bitmap);
        this.f26119b.setInput(this.f26120c);
        this.f26119b.forEach(this.f26121d);
        this.f26121d.copyTo(bitmap2);
    }

    @Override // com.github.mmin18.widget.c
    public boolean c(Context context, Bitmap bitmap, float f10) {
        if (this.f26118a == null) {
            try {
                RenderScript renderScriptCreate = RenderScript.create(context);
                this.f26118a = renderScriptCreate;
                this.f26119b = ScriptIntrinsicBlur.create(renderScriptCreate, Element.U8_4(renderScriptCreate));
            } catch (RSRuntimeException e10) {
                if (d(context)) {
                    throw e10;
                }
                a();
                return false;
            }
        }
        this.f26119b.setRadius(f10);
        Allocation allocationCreateFromBitmap = Allocation.createFromBitmap(this.f26118a, bitmap, Allocation.MipmapControl.MIPMAP_NONE, 1);
        this.f26120c = allocationCreateFromBitmap;
        this.f26121d = Allocation.createTyped(this.f26118a, allocationCreateFromBitmap.getType());
        return true;
    }
}
