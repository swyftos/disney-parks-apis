package com.snap.camerakit.internal;

import android.content.Context;
import com.snap.camerakit.extension.Extension;
import com.snap.camerakit.lenses.LensRepositoryInjector;
import com.snap.camerakit.lenses.Lenses;
import com.venuenext.vncoredata.utils.Utils;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class j extends ec2 implements hx {
    public final /* synthetic */ Context b;
    public final /* synthetic */ a5 c;
    public final /* synthetic */ Extension.Registry d;
    public final /* synthetic */ nj1 e;
    public final /* synthetic */ m53 f;
    public final /* synthetic */ gs5 g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(Context context, a5 a5Var, Extension.Registry registry, nj1 nj1Var, m53 m53Var, gs5 gs5Var) {
        super(1);
        this.b = context;
        this.c = a5Var;
        this.d = registry;
        this.e = nj1Var;
        this.f = m53Var;
        this.g = gs5Var;
    }

    public static final LensRepositoryInjector d(LensRepositoryInjector lensRepositoryInjector, Extension extension) {
        vc0.j(lensRepositoryInjector, "extendable");
        vc0.j(extension, "<anonymous parameter 1>");
        return new mg2(lensRepositoryInjector);
    }

    @Override // com.snap.camerakit.internal.hx
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public final b56 a(String str) {
        Extension.Point pointExtend;
        vc0.j(str, "groupId");
        if (vc0.f(str, Lenses.LENS_GROUP_ID_BUNDLED)) {
            return new ta(this.b, this.c);
        }
        if (!rn.r(str, "com.snap.camerakit.extension.lenses.injected", false)) {
            return new fe5(str, this.f, this.c, this.g);
        }
        b56 b56Var = e15.a;
        Extension.Registry registry = this.d;
        if (registry != null) {
            Extension.Transformer transformer = new Extension.Transformer() { // from class: com.snap.camerakit.internal.i
                public final Object invoke(Object obj, Extension extension) {
                    return j.d((LensRepositoryInjector) obj, extension);
                }
            };
            try {
                kd0 kd0Var = new kd0(str, this.c);
                try {
                    pointExtend = registry.extend(kd0Var, rn.h(rn.h(ez1.c(LensRepositoryInjector.class).toString(), " (Kotlin reflection is not available)", Utils.Str.EMPTY_STRING), "$", "."), transformer);
                    b56Var = kd0Var;
                } catch (ClassNotFoundException | LinkageError unused) {
                    b56Var = kd0Var;
                    pointExtend = m26.a;
                }
            } catch (ClassNotFoundException | LinkageError unused2) {
            }
            if (pointExtend != null) {
                xp3.a(ki1.b(pointExtend), this.e);
            }
        }
        return b56Var;
    }
}
