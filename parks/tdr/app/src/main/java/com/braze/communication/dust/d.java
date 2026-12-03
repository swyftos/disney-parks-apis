package com.braze.communication.dust;

import Ka.p;
import Xa.J;
import Xa.K;
import Za.s;
import com.braze.support.BrazeLogger;
import java.io.BufferedReader;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.jvm.internal.l;
import za.G;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class d extends l implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f14279a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f14280b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ BufferedReader f14281c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s f14282d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(BufferedReader bufferedReader, s sVar, Ca.e eVar) {
        super(2, eVar);
        this.f14281c = bufferedReader;
        this.f14282d = sVar;
    }

    public static final String a() {
        return "Caught unexpected exception in dust stream producer";
    }

    public final Ca.e create(Object obj, Ca.e eVar) {
        d dVar = new d(this.f14281c, this.f14282d, eVar);
        dVar.f14280b = obj;
        return dVar;
    }

    public final Object invoke(Object obj, Object obj2) {
        return create((J) obj, (Ca.e) obj2).invokeSuspend(G.a);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:25:0x0049  */
    /* JADX WARN: Code duplicated, block: B:26:0x005c  */
    public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
        final Exception exc;
        J j5;
        Object objF = Da.b.f();
        int i5 = this.f14279a;
        if (i5 == 0) {
            za.s.b(obj);
            J j6 = (J) this.f14280b;
            try {
                String line = this.f14281c.readLine();
                if (line == null) {
                    return G.a;
                }
                s sVar = this.f14282d;
                this.f14280b = j6;
                this.f14279a = 1;
                if (sVar.b(line, this) == objF) {
                    return objF;
                }
            } catch (Exception e5) {
                exc = e5;
                j5 = j6;
                if (K.d(j5)) {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, i.f14298d, BrazeLogger.Priority.D, (Throwable) exc, false, new Ka.a() { // from class: E2.a
                        public final Object invoke() {
                            return com.braze.communication.dust.d.a();
                        }
                    }, 8, (Object) null);
                } else {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, i.f14298d, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: E2.b
                        public final Object invoke() {
                            return com.braze.communication.dust.d.a(exc);
                        }
                    }, 14, (Object) null);
                }
            }
        } else {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j5 = (J) this.f14280b;
            try {
                za.s.b(obj);
            } catch (Exception e6) {
                exc = e6;
                if (K.d(j5)) {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, i.f14298d, BrazeLogger.Priority.D, (Throwable) exc, false, new Ka.a() { // from class: E2.a
                        public final Object invoke() {
                            return com.braze.communication.dust.d.a();
                        }
                    }, 8, (Object) null);
                } else {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, i.f14298d, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: E2.b
                        public final Object invoke() {
                            return com.braze.communication.dust.d.a(exc);
                        }
                    }, 14, (Object) null);
                }
            }
        }
        return G.a;
    }

    public static final String a(Exception exc) {
        return "Stream producer job cancelled " + exc;
    }
}
