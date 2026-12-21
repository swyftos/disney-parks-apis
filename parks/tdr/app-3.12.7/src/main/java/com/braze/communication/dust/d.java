package com.braze.communication.dust;

import Ka.p;
import Xa.L;
import Xa.M;
import Za.s;
import com.braze.support.BrazeLogger;
import java.io.BufferedReader;
import p144kotlin.coroutines.jvm.internal.l;
import p337za.G;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class d extends l implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f23757a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f23758b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ BufferedReader f23759c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s f23760d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(BufferedReader bufferedReader, s sVar, Ca.e eVar) {
        super(2, eVar);
        this.f23759c = bufferedReader;
        this.f23760d = sVar;
    }

    public static final String a() {
        return "Caught unexpected exception in dust stream producer";
    }

    @Override // p144kotlin.coroutines.jvm.internal.a
    public final Ca.e create(Object obj, Ca.e eVar) {
        d dVar = new d(this.f23759c, this.f23760d, eVar);
        dVar.f23758b = obj;
        return dVar;
    }

    @Override // Ka.p
    public final Object invoke(Object obj, Object obj2) {
        return ((d) create((L) obj, (Ca.e) obj2)).invokeSuspend(G.f62060a);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0049  */
    /* JADX WARN: Code duplicated, block: B:26:0x005c  */
    @Override // p144kotlin.coroutines.jvm.internal.a
    public final Object invokeSuspend(Object obj) {
        final Exception exc;
        L l10;
        Object objF = Da.b.f();
        int i10 = this.f23757a;
        if (i10 == 0) {
            p337za.s.b(obj);
            L l11 = (L) this.f23758b;
            try {
                String line = this.f23759c.readLine();
                if (line == null) {
                    return G.f62060a;
                }
                s sVar = this.f23760d;
                this.f23758b = l11;
                this.f23757a = 1;
                if (sVar.b(line, this) == objF) {
                    return objF;
                }
            } catch (Exception e10) {
                exc = e10;
                l10 = l11;
                if (M.d(l10)) {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, i.f23776d, BrazeLogger.Priority.D, (Throwable) exc, false, new Ka.a() { // from class: D2.a
                        @Override // Ka.a
                        public final Object invoke() {
                            return com.braze.communication.dust.d.a();
                        }
                    }, 8, (Object) null);
                } else {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, i.f23776d, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: D2.b
                        @Override // Ka.a
                        public final Object invoke() {
                            return com.braze.communication.dust.d.a(exc);
                        }
                    }, 14, (Object) null);
                }
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l10 = (L) this.f23758b;
            try {
                p337za.s.b(obj);
            } catch (Exception e11) {
                exc = e11;
                if (M.d(l10)) {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, i.f23776d, BrazeLogger.Priority.D, (Throwable) exc, false, new Ka.a() { // from class: D2.a
                        @Override // Ka.a
                        public final Object invoke() {
                            return com.braze.communication.dust.d.a();
                        }
                    }, 8, (Object) null);
                } else {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, i.f23776d, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: D2.b
                        @Override // Ka.a
                        public final Object invoke() {
                            return com.braze.communication.dust.d.a(exc);
                        }
                    }, 14, (Object) null);
                }
            }
        }
        return G.f62060a;
    }

    public static final String a(Exception exc) {
        return "Stream producer job cancelled " + exc;
    }
}
