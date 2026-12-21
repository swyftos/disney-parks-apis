package com.github.mmin18.widget;

import android.content.Context;
import android.graphics.Bitmap;
import android.renderscript.RSRuntimeException;
import androidx.renderscript.Allocation;
import androidx.renderscript.Element;
import androidx.renderscript.RenderScript;
import androidx.renderscript.ScriptIntrinsicBlur;

/* JADX INFO: compiled from: AndroidXBlurImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class b implements c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static Boolean f26112e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private RenderScript f26113a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ScriptIntrinsicBlur f26114b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Allocation f26115c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Allocation f26116d;

    static boolean d(Context context) {
        if (f26112e == null && context != null) {
            f26112e = Boolean.valueOf((context.getApplicationInfo().flags & 2) != 0);
        }
        return f26112e == Boolean.TRUE;
    }

    @Override // com.github.mmin18.widget.c
    public void a() {
        Allocation allocation = this.f26115c;
        if (allocation != null) {
            allocation.destroy();
            this.f26115c = null;
        }
        Allocation allocation2 = this.f26116d;
        if (allocation2 != null) {
            allocation2.destroy();
            this.f26116d = null;
        }
        ScriptIntrinsicBlur scriptIntrinsicBlur = this.f26114b;
        if (scriptIntrinsicBlur != null) {
            scriptIntrinsicBlur.destroy();
            this.f26114b = null;
        }
        RenderScript renderScript = this.f26113a;
        if (renderScript != null) {
            renderScript.destroy();
            this.f26113a = null;
        }
    }

    @Override // com.github.mmin18.widget.c
    public void b(Bitmap bitmap, Bitmap bitmap2) {
        this.f26115c.copyFrom(bitmap);
        this.f26114b.setInput(this.f26115c);
        this.f26114b.forEach(this.f26116d);
        this.f26116d.copyTo(bitmap2);
    }

    @Override // com.github.mmin18.widget.c
    public boolean c(Context context, Bitmap bitmap, float f10) {
        if (this.f26113a == null) {
            try {
                RenderScript renderScriptCreate = RenderScript.create(context);
                this.f26113a = renderScriptCreate;
                this.f26114b = ScriptIntrinsicBlur.create(renderScriptCreate, Element.U8_4(renderScriptCreate));
            } catch (RSRuntimeException e10) {
                if (d(context)) {
                    throw e10;
                }
                a();
                return false;
            }
        }
        this.f26114b.setRadius(f10);
        Allocation allocationCreateFromBitmap = Allocation.createFromBitmap(this.f26113a, bitmap, Allocation.MipmapControl.MIPMAP_NONE, 1);
        this.f26115c = allocationCreateFromBitmap;
        this.f26116d = Allocation.createTyped(this.f26113a, allocationCreateFromBitmap.getType());
        return true;
    }
}
