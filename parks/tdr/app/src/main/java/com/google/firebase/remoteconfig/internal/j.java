package com.google.firebase.remoteconfig.internal;

import X4.AbstractC0766j;
import X4.C0769m;
import X4.InterfaceC0759c;
import X4.InterfaceC0765i;
import android.text.format.DateUtils;
import com.google.firebase.remoteconfig.FirebaseRemoteConfigClientException;
import com.google.firebase.remoteconfig.FirebaseRemoteConfigException;
import com.google.firebase.remoteconfig.FirebaseRemoteConfigFetchThrottledException;
import com.google.firebase.remoteconfig.FirebaseRemoteConfigServerException;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: ConfigFetchHandler.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class j {
    public static final long j = TimeUnit.HOURS.toSeconds(12);
    static final int[] k = {2, 4, 8, 16, 32, 64, 128, 256};
    private final p011e6.f a;
    private final p008d6.b<C5.a> b;
    private final Executor c;
    private final B4.e d;
    private final Random e;
    private final d f;
    private final ConfigFetchHttpClient g;
    private final m h;
    private final Map<String, String> i;

    /* JADX INFO: compiled from: ConfigFetchHandler.java */
    public static class a {
        private final Date a;
        private final int b;
        private final e c;
        private final String d;

        private a(Date date, int i, e eVar, String str) {
            this.a = date;
            this.b = i;
            this.c = eVar;
            this.d = str;
        }

        public static a a(Date date) {
            return new a(date, 1, null, null);
        }

        public static a b(e eVar, String str) {
            return new a(eVar.e(), 0, eVar, str);
        }

        public static a c(Date date) {
            return new a(date, 2, null, null);
        }

        public e d() {
            return this.c;
        }

        String e() {
            return this.d;
        }

        int f() {
            return this.b;
        }
    }

    public j(p011e6.f fVar, p008d6.b<C5.a> bVar, Executor executor, B4.e eVar, Random random, d dVar, ConfigFetchHttpClient configFetchHttpClient, m mVar, Map<String, String> map) {
        this.a = fVar;
        this.b = bVar;
        this.c = executor;
        this.d = eVar;
        this.e = random;
        this.f = dVar;
        this.g = configFetchHttpClient;
        this.h = mVar;
        this.i = map;
    }

    public static /* synthetic */ AbstractC0766j a(j jVar, Date date, AbstractC0766j abstractC0766j) {
        jVar.u(abstractC0766j, date);
        return abstractC0766j;
    }

    public static /* synthetic */ AbstractC0766j b(j jVar, AbstractC0766j abstractC0766j, AbstractC0766j abstractC0766j2, Date date, AbstractC0766j abstractC0766j3) {
        jVar.getClass();
        if (abstractC0766j.r()) {
            return !abstractC0766j2.r() ? C0769m.e(new FirebaseRemoteConfigClientException("Firebase Installations failed to get installation auth token for fetch.", abstractC0766j2.m())) : jVar.k((String) abstractC0766j.n(), ((com.google.firebase.installations.f) abstractC0766j2.n()).b(), date);
        }
        return C0769m.e(new FirebaseRemoteConfigClientException("Firebase Installations failed to get installation ID for fetch.", abstractC0766j.m()));
    }

    private boolean e(long j2, Date date) {
        Date dateD = this.h.d();
        if (dateD.equals(m.d)) {
            return false;
        }
        return date.before(new Date(dateD.getTime() + TimeUnit.SECONDS.toMillis(j2)));
    }

    private FirebaseRemoteConfigServerException f(FirebaseRemoteConfigServerException firebaseRemoteConfigServerException) throws FirebaseRemoteConfigClientException {
        String str;
        int iA = firebaseRemoteConfigServerException.a();
        if (iA == 401) {
            str = "The request did not have the required credentials. Please make sure your google-services.json is valid.";
        } else if (iA == 403) {
            str = "The user is not authorized to access the project. Please make sure you are using the API key that corresponds to your Firebase project.";
        } else {
            if (iA == 429) {
                throw new FirebaseRemoteConfigClientException("The throttled response from the server was not handled correctly by the FRC SDK.");
            }
            if (iA != 500) {
                switch (iA) {
                    case 502:
                    case 503:
                    case 504:
                        str = "The server is unavailable. Please try again later.";
                        break;
                    default:
                        str = "The server returned an unexpected error.";
                        break;
                }
            } else {
                str = "There was an internal server error.";
            }
        }
        return new FirebaseRemoteConfigServerException(firebaseRemoteConfigServerException.a(), "Fetch failed: " + str, firebaseRemoteConfigServerException);
    }

    private String g(long j2) {
        return String.format("Fetch is throttled. Please wait before calling fetch again: %s", DateUtils.formatElapsedTime(TimeUnit.MILLISECONDS.toSeconds(j2)));
    }

    private a j(String str, String str2, Date date) throws FirebaseRemoteConfigException {
        Date date2;
        try {
            date2 = date;
            try {
                a aVarFetch = this.g.fetch(this.g.d(), str, str2, p(), this.h.c(), this.i, n(), date2);
                if (aVarFetch.e() != null) {
                    this.h.i(aVarFetch.e());
                }
                this.h.f();
                return aVarFetch;
            } catch (FirebaseRemoteConfigServerException e) {
                e = e;
                FirebaseRemoteConfigServerException firebaseRemoteConfigServerException = e;
                m.a aVarS = s(firebaseRemoteConfigServerException.a(), date2);
                if (r(aVarS, firebaseRemoteConfigServerException.a())) {
                    throw new FirebaseRemoteConfigFetchThrottledException(aVarS.a().getTime());
                }
                throw f(firebaseRemoteConfigServerException);
            }
        } catch (FirebaseRemoteConfigServerException e2) {
            e = e2;
            date2 = date;
        }
    }

    private AbstractC0766j<a> k(String str, String str2, Date date) {
        try {
            final a aVarJ = j(str, str2, date);
            return aVarJ.f() != 0 ? C0769m.f(aVarJ) : this.f.i(aVarJ.d()).t(this.c, new InterfaceC0765i() { // from class: com.google.firebase.remoteconfig.internal.i
                @Override // X4.InterfaceC0765i
                public final AbstractC0766j a(Object obj) {
                    return C0769m.f(aVarJ);
                }
            });
        } catch (FirebaseRemoteConfigException e) {
            return C0769m.e(e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public AbstractC0766j<a> l(AbstractC0766j<e> abstractC0766j, long j2) {
        AbstractC0766j abstractC0766jL;
        final Date date = new Date(this.d.a());
        if (abstractC0766j.r() && e(j2, date)) {
            return C0769m.f(a.c(date));
        }
        Date dateM = m(date);
        if (dateM != null) {
            abstractC0766jL = C0769m.e(new FirebaseRemoteConfigFetchThrottledException(g(dateM.getTime() - date.getTime()), dateM.getTime()));
        } else {
            final AbstractC0766j<String> id = this.a.getId();
            final AbstractC0766j<com.google.firebase.installations.f> abstractC0766jA = this.a.a(false);
            abstractC0766jL = C0769m.k(id, abstractC0766jA).l(this.c, new InterfaceC0759c() { // from class: com.google.firebase.remoteconfig.internal.g
                @Override // X4.InterfaceC0759c
                public final Object a(AbstractC0766j abstractC0766j2) {
                    return j.b(this.a, id, abstractC0766jA, date, abstractC0766j2);
                }
            });
        }
        return abstractC0766jL.l(this.c, new InterfaceC0759c() { // from class: com.google.firebase.remoteconfig.internal.h
            @Override // X4.InterfaceC0759c
            public final Object a(AbstractC0766j abstractC0766j2) {
                return j.a(this.a, date, abstractC0766j2);
            }
        });
    }

    private Date m(Date date) {
        Date dateA = this.h.a().a();
        if (date.before(dateA)) {
            return dateA;
        }
        return null;
    }

    private Long n() {
        C5.a aVar = this.b.get();
        if (aVar == null) {
            return null;
        }
        return (Long) aVar.d(true).get("_fot");
    }

    private long o(int i) {
        TimeUnit timeUnit = TimeUnit.MINUTES;
        int[] iArr = k;
        long millis = timeUnit.toMillis(iArr[Math.min(i, iArr.length) - 1]);
        return (millis / 2) + ((long) this.e.nextInt((int) millis));
    }

    private Map<String, String> p() {
        HashMap map = new HashMap();
        C5.a aVar = this.b.get();
        if (aVar != null) {
            for (Map.Entry<String, Object> entry : aVar.d(false).entrySet()) {
                map.put(entry.getKey(), entry.getValue().toString());
            }
        }
        return map;
    }

    private boolean q(int i) {
        return i == 429 || i == 502 || i == 503 || i == 504;
    }

    private boolean r(m.a aVar, int i) {
        return aVar.b() > 1 || i == 429;
    }

    private m.a s(int i, Date date) {
        if (q(i)) {
            t(date);
        }
        return this.h.a();
    }

    private void t(Date date) {
        int iB = this.h.a().b() + 1;
        this.h.g(iB, new Date(date.getTime() + o(iB)));
    }

    private void u(AbstractC0766j<a> abstractC0766j, Date date) {
        if (abstractC0766j.r()) {
            this.h.k(date);
            return;
        }
        Exception excM = abstractC0766j.m();
        if (excM == null) {
            return;
        }
        if (excM instanceof FirebaseRemoteConfigFetchThrottledException) {
            this.h.l();
        } else {
            this.h.j();
        }
    }

    public AbstractC0766j<a> h() {
        return i(this.h.e());
    }

    public AbstractC0766j<a> i(final long j2) {
        return this.f.e().l(this.c, new InterfaceC0759c() { // from class: com.google.firebase.remoteconfig.internal.f
            @Override // X4.InterfaceC0759c
            public final Object a(AbstractC0766j abstractC0766j) {
                return this.a.l(abstractC0766j, j2);
            }
        });
    }
}
