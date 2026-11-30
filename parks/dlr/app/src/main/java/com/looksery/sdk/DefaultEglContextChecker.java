package com.looksery.sdk;

import android.opengl.EGL14;
import android.opengl.EGLContext;
import com.snap.camerakit.internal.vd5;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class DefaultEglContextChecker implements EglContextChecker {
    private final String callSiteTag;
    private final EGLContext initialEglContext;

    public DefaultEglContextChecker(String str, EGLContext eGLContext) {
        if (str == null) {
            throw new IllegalArgumentException("Please provide caller context");
        }
        if (eGLContext == null || eGLContext == EGL14.EGL_NO_CONTEXT) {
            throw new IllegalArgumentException("Please provide valid EGL context");
        }
        this.callSiteTag = str;
        this.initialEglContext = eGLContext;
    }

    private static String eglContextHandleToHex(EGLContext eGLContext) {
        return Long.toHexString(eGLContext.getNativeHandle());
    }

    @Override // com.looksery.sdk.EglContextChecker
    public void check(String str) {
        String str2;
        EGLContext eGLContextEglGetCurrentContext = EGL14.eglGetCurrentContext();
        if (this.initialEglContext.equals(eGLContextEglGetCurrentContext)) {
            return;
        }
        String str3 = this.callSiteTag + '#' + str;
        if (eGLContextEglGetCurrentContext == null || eGLContextEglGetCurrentContext == EGL14.EGL_NO_CONTEXT) {
            str2 = str3 + " called without EGL context";
        } else {
            str2 = str3 + " called with EGL context: 0x" + eglContextHandleToHex(eGLContextEglGetCurrentContext) + " expected: 0x" + eglContextHandleToHex(this.initialEglContext);
        }
        throw new IllegalStateException(str2);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("DefaultEglContextChecker{callSiteTag='");
        sb.append(this.callSiteTag);
        sb.append("', initialEglContext=0x");
        return vd5.a(sb, eglContextHandleToHex(this.initialEglContext), '}');
    }
}
