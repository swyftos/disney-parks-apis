package com.google.android.gms.internal.gtm;

import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.VisibleForTesting;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.URLConnectionInstrumentation;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLConnection;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.zip.GZIPOutputStream;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Instrumented
final class zzck extends zzan {
    private static final byte[] zzabr = "\n".getBytes();
    private final String zzabp;
    private final zzcv zzabq;

    zzck(zzap zzapVar) {
        super(zzapVar);
        this.zzabp = String.format("%s/%s (Linux; U; Android %s; %s; %s Build/%s)", "GoogleAnalytics", zzao.VERSION, Build.VERSION.RELEASE, zzcz.zza(Locale.getDefault()), Build.MODEL, Build.ID);
        this.zzabq = new zzcv(zzapVar.zzcn());
    }

    @Override // com.google.android.gms.internal.gtm.zzan
    protected final void zzaw() {
        zza("Network initialized. User agent", this.zzabp);
    }

    public final boolean zzfr() {
        NetworkInfo activeNetworkInfo;
        com.google.android.gms.analytics.zzk.zzav();
        zzdb();
        try {
            activeNetworkInfo = ((ConnectivityManager) getContext().getSystemService(AnalyticsConstants.CONNECTIVITY)).getActiveNetworkInfo();
        } catch (SecurityException unused) {
            activeNetworkInfo = null;
        }
        if (activeNetworkInfo != null && activeNetworkInfo.isConnected()) {
            return true;
        }
        zzq("No network connectivity");
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x005d  */
    /* JADX WARN: Code duplicated, block: B:21:0x008a  */
    /* JADX WARN: Code duplicated, block: B:23:0x0096 A[LOOP:0: B:19:0x0084->B:23:0x0096, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:26:0x00a8 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:27:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:29:0x00af  */
    /* JADX WARN: Code duplicated, block: B:30:0x00b5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:31:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:32:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:34:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:36:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:38:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:41:0x0100  */
    /* JADX WARN: Code duplicated, block: B:44:0x0113  */
    /* JADX WARN: Code duplicated, block: B:46:0x0127  */
    /* JADX WARN: Code duplicated, block: B:47:0x0131  */
    /* JADX WARN: Code duplicated, block: B:49:0x0143  */
    /* JADX WARN: Code duplicated, block: B:52:0x014f  */
    /* JADX WARN: Code duplicated, block: B:56:0x0157  */
    /* JADX WARN: Code duplicated, block: B:58:0x015d  */
    /* JADX WARN: Code duplicated, block: B:59:0x0167  */
    /* JADX WARN: Code duplicated, block: B:61:0x017a  */
    /* JADX WARN: Code duplicated, block: B:62:0x0184  */
    /* JADX WARN: Code duplicated, block: B:65:0x0190  */
    /* JADX WARN: Code duplicated, block: B:71:0x00a2 A[EDGE_INSN: B:71:0x00a2->B:24:0x00a2 BREAK  A[LOOP:0: B:19:0x0084->B:23:0x0096], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:72:0x01ac A[EDGE_INSN: B:72:0x01ac->B:69:0x01ac BREAK  A[LOOP:1: B:42:0x010d->B:78:?], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:73:0x01ac A[EDGE_INSN: B:73:0x01ac->B:69:0x01ac BREAK  A[LOOP:1: B:42:0x010d->B:78:?], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:75:0x0149 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:76:0x0156 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:77:0x018a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:78:? A[LOOP:1: B:42:0x010d->B:78:?, LOOP_END, SYNTHETIC] */
    public final List<Long> zzb(List<zzcd> list) throws Throwable {
        boolean z;
        boolean z2;
        ArrayList arrayList;
        String strZza;
        String strZza2;
        byte[] bytes;
        URL urlZzd;
        URL urlZzb;
        zzcl zzclVar;
        ArrayList arrayList2;
        URL urlZzfs;
        int iZza;
        com.google.android.gms.analytics.zzk.zzav();
        zzdb();
        Preconditions.checkNotNull(list);
        if (!zzcp().zzew().isEmpty() && this.zzabq.zzj(((long) zzby.zzaab.get().intValue()) * 1000)) {
            z = zzbg.zzz(zzby.zzzu.get()) != zzbg.NONE;
            z2 = zzbm.zzaa(zzby.zzzv.get()) == zzbm.GZIP;
            if (z) {
                Preconditions.checkArgument(!list.isEmpty());
                zza("Uploading batched hits. compression, count", Boolean.valueOf(z2), Integer.valueOf(list.size()));
                zzclVar = new zzcl(this);
                arrayList2 = new ArrayList();
                for (zzcd zzcdVar : list) {
                    if (zzclVar.zze(zzcdVar)) {
                        break;
                    }
                    arrayList2.add(Long.valueOf(zzcdVar.zzfg()));
                }
                if (zzclVar.zzfu() == 0) {
                    return arrayList2;
                }
                urlZzfs = zzfs();
                if (urlZzfs == null) {
                    zzu("Failed to build batching endpoint url");
                } else {
                    if (z2) {
                        iZza = zzb(urlZzfs, zzclVar.getPayload());
                    } else {
                        iZza = zza(urlZzfs, zzclVar.getPayload());
                    }
                    if (200 == iZza) {
                        zza("Batched upload completed. Hits batched", Integer.valueOf(zzclVar.zzfu()));
                        return arrayList2;
                    }
                    zza("Network error uploading hits. status code", Integer.valueOf(iZza));
                    if (zzcp().zzew().contains(Integer.valueOf(iZza))) {
                        zzt("Server instructed the client to stop batching");
                        this.zzabq.start();
                    }
                }
                return Collections.EMPTY_LIST;
            }
            arrayList = new ArrayList(list.size());
            for (zzcd zzcdVar2 : list) {
                Preconditions.checkNotNull(zzcdVar2);
                strZza = zza(zzcdVar2, !zzcdVar2.zzfj());
                if (strZza == null) {
                    zzco().zza(zzcdVar2, "Error formatting hit for upload");
                } else if (strZza.length() <= zzby.zzzt.get().intValue()) {
                    urlZzb = zzb(zzcdVar2, strZza);
                    if (urlZzb == null) {
                        zzu("Failed to build collect GET endpoint url");
                        break;
                    }
                    if (zza(urlZzb) != 200) {
                        return arrayList;
                    }
                } else {
                    strZza2 = zza(zzcdVar2, false);
                    if (strZza2 == null) {
                        zzco().zza(zzcdVar2, "Error formatting hit for POST upload");
                    } else {
                        bytes = strZza2.getBytes();
                        if (bytes.length > zzby.zzzy.get().intValue()) {
                            zzco().zza(zzcdVar2, "Hit payload exceeds size limit");
                        } else {
                            urlZzd = zzd(zzcdVar2);
                            if (urlZzd == null) {
                                zzu("Failed to build collect POST endpoint url");
                                break;
                            }
                            if (zza(urlZzd, bytes) == 200) {
                                break;
                            }
                        }
                    }
                }
                arrayList.add(Long.valueOf(zzcdVar2.zzfg()));
                if (arrayList.size() >= zzbq.zzer()) {
                    break;
                }
            }
            return arrayList;
        }
        z = false;
        if (z) {
            Preconditions.checkArgument(!list.isEmpty());
            zza("Uploading batched hits. compression, count", Boolean.valueOf(z2), Integer.valueOf(list.size()));
            zzclVar = new zzcl(this);
            arrayList2 = new ArrayList();
            while (r9.hasNext()) {
                if (zzclVar.zze(zzcdVar)) {
                    break;
                    break;
                }
                arrayList2.add(Long.valueOf(zzcdVar.zzfg()));
            }
            if (zzclVar.zzfu() == 0) {
                return arrayList2;
            }
            urlZzfs = zzfs();
            if (urlZzfs == null) {
                zzu("Failed to build batching endpoint url");
            } else {
                if (z2) {
                    iZza = zzb(urlZzfs, zzclVar.getPayload());
                } else {
                    iZza = zza(urlZzfs, zzclVar.getPayload());
                }
                if (200 == iZza) {
                    zza("Batched upload completed. Hits batched", Integer.valueOf(zzclVar.zzfu()));
                    return arrayList2;
                }
                zza("Network error uploading hits. status code", Integer.valueOf(iZza));
                if (zzcp().zzew().contains(Integer.valueOf(iZza))) {
                    zzt("Server instructed the client to stop batching");
                    this.zzabq.start();
                }
            }
            return Collections.EMPTY_LIST;
        }
        arrayList = new ArrayList(list.size());
        while (r9.hasNext()) {
            Preconditions.checkNotNull(zzcdVar2);
            strZza = zza(zzcdVar2, !zzcdVar2.zzfj());
            if (strZza == null) {
                zzco().zza(zzcdVar2, "Error formatting hit for upload");
            } else if (strZza.length() <= zzby.zzzt.get().intValue()) {
                urlZzb = zzb(zzcdVar2, strZza);
                if (urlZzb == null) {
                    zzu("Failed to build collect GET endpoint url");
                    break;
                }
                if (zza(urlZzb) != 200) {
                    return arrayList;
                }
            } else {
                strZza2 = zza(zzcdVar2, false);
                if (strZza2 == null) {
                    zzco().zza(zzcdVar2, "Error formatting hit for POST upload");
                } else {
                    bytes = strZza2.getBytes();
                    if (bytes.length > zzby.zzzy.get().intValue()) {
                        zzco().zza(zzcdVar2, "Hit payload exceeds size limit");
                    } else {
                        urlZzd = zzd(zzcdVar2);
                        if (urlZzd == null) {
                            zzu("Failed to build collect POST endpoint url");
                            break;
                        }
                        if (zza(urlZzd, bytes) == 200) {
                            break;
                            break;
                        }
                    }
                }
            }
            arrayList.add(Long.valueOf(zzcdVar2.zzfg()));
            if (arrayList.size() >= zzbq.zzer()) {
                break;
                break;
            }
        }
        return arrayList;
    }

    private final int zza(URL url) {
        Preconditions.checkNotNull(url);
        zzb("GET request", url);
        HttpURLConnection httpURLConnectionZzb = null;
        try {
            try {
                httpURLConnectionZzb = zzb(url);
                httpURLConnectionZzb.connect();
                zza(httpURLConnectionZzb);
                int responseCode = httpURLConnectionZzb.getResponseCode();
                if (responseCode == 200) {
                    zzcs().zzcl();
                }
                zzb("GET status", Integer.valueOf(responseCode));
                httpURLConnectionZzb.disconnect();
                return responseCode;
            } catch (IOException e) {
                zzd("Network GET connection error", e);
                if (httpURLConnectionZzb == null) {
                    return 0;
                }
                httpURLConnectionZzb.disconnect();
                return 0;
            }
        } catch (Throwable th) {
            if (httpURLConnectionZzb != null) {
                httpURLConnectionZzb.disconnect();
            }
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:42:0x0093  */
    /* JADX WARN: Code duplicated, block: B:49:0x0089 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:54:? A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v3, types: [java.net.HttpURLConnection] */
    /* JADX WARN: Type inference failed for: r5v6 */
    private final int zza(URL url, byte[] bArr) throws Throwable {
        ?? r5;
        HttpURLConnection httpURLConnectionZzb;
        Preconditions.checkNotNull(url);
        Preconditions.checkNotNull(bArr);
        zzb("POST bytes, url", Integer.valueOf(bArr.length), url);
        if (zzam.zzda()) {
            zza("Post payload\n", new String(bArr));
        }
        OutputStream outputStream = null;
        try {
            try {
                getContext().getPackageName();
                httpURLConnectionZzb = zzb(url);
                try {
                    httpURLConnectionZzb.setDoOutput(true);
                    httpURLConnectionZzb.setFixedLengthStreamingMode(bArr.length);
                    httpURLConnectionZzb.connect();
                    outputStream = httpURLConnectionZzb.getOutputStream();
                    outputStream.write(bArr);
                    zza(httpURLConnectionZzb);
                    int responseCode = httpURLConnectionZzb.getResponseCode();
                    if (responseCode == 200) {
                        zzcs().zzcl();
                    }
                    zzb("POST status", Integer.valueOf(responseCode));
                    try {
                        outputStream.close();
                    } catch (IOException e) {
                        zze("Error closing http post connection output stream", e);
                    }
                    httpURLConnectionZzb.disconnect();
                    return responseCode;
                } catch (IOException e2) {
                    e = e2;
                    zzd("Network POST connection error", e);
                    if (outputStream != null) {
                        try {
                            outputStream.close();
                        } catch (IOException e3) {
                            zze("Error closing http post connection output stream", e3);
                        }
                    }
                    if (httpURLConnectionZzb == null) {
                        return 0;
                    }
                    httpURLConnectionZzb.disconnect();
                    return 0;
                }
            } catch (Throwable th) {
                th = th;
                r5 = url;
                if (0 != 0) {
                    try {
                        outputStream.close();
                    } catch (IOException e4) {
                        zze("Error closing http post connection output stream", e4);
                    }
                }
                if (r5 != 0) {
                    r5.disconnect();
                    throw th;
                }
                throw th;
            }
        } catch (IOException e5) {
            e = e5;
            httpURLConnectionZzb = null;
        } catch (Throwable th2) {
            th = th2;
            r5 = 0;
            if (0 != 0) {
                outputStream.close();
            }
            if (r5 != 0) {
                r5.disconnect();
                throw th;
            }
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:52:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:56:0x00e9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:66:? A[SYNTHETIC] */
    private final int zzb(URL url, byte[] bArr) throws Throwable {
        HttpURLConnection httpURLConnection;
        Preconditions.checkNotNull(url);
        Preconditions.checkNotNull(bArr);
        OutputStream outputStream = null;
        try {
            getContext().getPackageName();
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
            gZIPOutputStream.write(bArr);
            gZIPOutputStream.close();
            byteArrayOutputStream.close();
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            zza("POST compressed size, ratio %, url", Integer.valueOf(byteArray.length), Long.valueOf((((long) byteArray.length) * 100) / ((long) bArr.length)), url);
            if (byteArray.length > bArr.length) {
                zzc("Compressed payload is larger then uncompressed. compressed, uncompressed", Integer.valueOf(byteArray.length), Integer.valueOf(bArr.length));
            }
            if (zzam.zzda()) {
                String str = new String(bArr);
                zza("Post payload", str.length() != 0 ? "\n".concat(str) : new String("\n"));
            }
            HttpURLConnection httpURLConnectionZzb = zzb(url);
            try {
                httpURLConnectionZzb.setDoOutput(true);
                httpURLConnectionZzb.addRequestProperty("Content-Encoding", "gzip");
                httpURLConnectionZzb.setFixedLengthStreamingMode(byteArray.length);
                httpURLConnectionZzb.connect();
                OutputStream outputStream2 = httpURLConnectionZzb.getOutputStream();
                try {
                    outputStream2.write(byteArray);
                    outputStream2.close();
                    zza(httpURLConnectionZzb);
                    int responseCode = httpURLConnectionZzb.getResponseCode();
                    if (responseCode == 200) {
                        zzcs().zzcl();
                    }
                    zzb("POST status", Integer.valueOf(responseCode));
                    httpURLConnectionZzb.disconnect();
                    return responseCode;
                } catch (IOException e) {
                    httpURLConnection = httpURLConnectionZzb;
                    e = e;
                    outputStream = outputStream2;
                    try {
                        zzd("Network compressed POST connection error", e);
                        if (outputStream != null) {
                            try {
                                outputStream.close();
                            } catch (IOException e2) {
                                zze("Error closing http compressed post connection output stream", e2);
                            }
                        }
                        if (httpURLConnection == null) {
                            return 0;
                        }
                        httpURLConnection.disconnect();
                        return 0;
                    } catch (Throwable th) {
                        th = th;
                        if (outputStream != null) {
                            try {
                                outputStream.close();
                            } catch (IOException e3) {
                                zze("Error closing http compressed post connection output stream", e3);
                            }
                        }
                        if (httpURLConnection != null) {
                            httpURLConnection.disconnect();
                            throw th;
                        }
                        throw th;
                    }
                } catch (Throwable th2) {
                    httpURLConnection = httpURLConnectionZzb;
                    th = th2;
                    outputStream = outputStream2;
                    if (outputStream != null) {
                        outputStream.close();
                    }
                    if (httpURLConnection != null) {
                        httpURLConnection.disconnect();
                        throw th;
                    }
                    throw th;
                }
            } catch (IOException e4) {
                httpURLConnection = httpURLConnectionZzb;
                e = e4;
            } catch (Throwable th3) {
                httpURLConnection = httpURLConnectionZzb;
                th = th3;
            }
        } catch (IOException e5) {
            e = e5;
            httpURLConnection = null;
        } catch (Throwable th4) {
            th = th4;
            httpURLConnection = null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0014, code lost:
    
        r4 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0015, code lost:
    
        zze("Error closing http connection input stream", r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0018, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void zza(HttpURLConnection httpURLConnection) throws Throwable {
        InputStream inputStream;
        try {
            inputStream = httpURLConnection.getInputStream();
            try {
                do {
                } while (inputStream.read(new byte[1024]) > 0);
                inputStream.close();
            } catch (Throwable th) {
                th = th;
                if (inputStream != null) {
                    try {
                        inputStream.close();
                    } catch (IOException e) {
                        zze("Error closing http connection input stream", e);
                    }
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            inputStream = null;
        }
    }

    @VisibleForTesting
    private final HttpURLConnection zzb(URL url) throws IOException {
        URLConnection uRLConnectionOpenConnection = URLConnectionInstrumentation.openConnection(url.openConnection());
        if (!(uRLConnectionOpenConnection instanceof HttpURLConnection)) {
            throw new IOException("Failed to obtain http connection");
        }
        HttpURLConnection httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
        httpURLConnection.setDefaultUseCaches(false);
        httpURLConnection.setConnectTimeout(zzby.zzaad.get().intValue());
        httpURLConnection.setReadTimeout(zzby.zzaae.get().intValue());
        httpURLConnection.setInstanceFollowRedirects(false);
        httpURLConnection.setRequestProperty("User-Agent", this.zzabp);
        httpURLConnection.setDoInput(true);
        return httpURLConnection;
    }

    private final URL zzd(zzcd zzcdVar) {
        String str;
        String strConcat;
        if (zzcdVar.zzfj()) {
            String strValueOf = String.valueOf(zzbq.zzet());
            String strValueOf2 = String.valueOf(zzbq.zzev());
            if (strValueOf2.length() != 0) {
                strConcat = strValueOf.concat(strValueOf2);
            } else {
                str = new String(strValueOf);
                strConcat = str;
            }
        } else {
            String strValueOf3 = String.valueOf(zzbq.zzeu());
            String strValueOf4 = String.valueOf(zzbq.zzev());
            if (strValueOf4.length() != 0) {
                strConcat = strValueOf3.concat(strValueOf4);
            } else {
                str = new String(strValueOf3);
                strConcat = str;
            }
        }
        try {
            return new URL(strConcat);
        } catch (MalformedURLException e) {
            zze("Error trying to parse the hardcoded host url", e);
            return null;
        }
    }

    private final URL zzb(zzcd zzcdVar, String str) {
        String string;
        if (zzcdVar.zzfj()) {
            String strZzet = zzbq.zzet();
            String strZzev = zzbq.zzev();
            StringBuilder sb = new StringBuilder(String.valueOf(strZzet).length() + 1 + String.valueOf(strZzev).length() + String.valueOf(str).length());
            sb.append(strZzet);
            sb.append(strZzev);
            sb.append("?");
            sb.append(str);
            string = sb.toString();
        } else {
            String strZzeu = zzbq.zzeu();
            String strZzev2 = zzbq.zzev();
            StringBuilder sb2 = new StringBuilder(String.valueOf(strZzeu).length() + 1 + String.valueOf(strZzev2).length() + String.valueOf(str).length());
            sb2.append(strZzeu);
            sb2.append(strZzev2);
            sb2.append("?");
            sb2.append(str);
            string = sb2.toString();
        }
        try {
            return new URL(string);
        } catch (MalformedURLException e) {
            zze("Error trying to parse the hardcoded host url", e);
            return null;
        }
    }

    private final URL zzfs() {
        String strValueOf = String.valueOf(zzbq.zzet());
        String strValueOf2 = String.valueOf(zzby.zzzs.get());
        try {
            return new URL(strValueOf2.length() != 0 ? strValueOf.concat(strValueOf2) : new String(strValueOf));
        } catch (MalformedURLException e) {
            zze("Error trying to parse the hardcoded host url", e);
            return null;
        }
    }

    @VisibleForTesting
    final String zza(zzcd zzcdVar, boolean z) {
        String strValueOf;
        Preconditions.checkNotNull(zzcdVar);
        StringBuilder sb = new StringBuilder();
        try {
            for (Map.Entry<String, String> entry : zzcdVar.zzdm().entrySet()) {
                String key = entry.getKey();
                if (!"ht".equals(key) && !"qt".equals(key) && !"AppUID".equals(key) && !"z".equals(key) && !"_gmsv".equals(key)) {
                    zza(sb, key, entry.getValue());
                }
            }
            zza(sb, "ht", String.valueOf(zzcdVar.zzfh()));
            zza(sb, "qt", String.valueOf(zzcn().currentTimeMillis() - zzcdVar.zzfh()));
            if (z) {
                long jZzfk = zzcdVar.zzfk();
                if (jZzfk != 0) {
                    strValueOf = String.valueOf(jZzfk);
                } else {
                    strValueOf = String.valueOf(zzcdVar.zzfg());
                }
                zza(sb, "z", strValueOf);
            }
            return sb.toString();
        } catch (UnsupportedEncodingException e) {
            zze("Failed to encode name or value", e);
            return null;
        }
    }

    private static void zza(StringBuilder sb, String str, String str2) throws UnsupportedEncodingException {
        if (sb.length() != 0) {
            sb.append('&');
        }
        sb.append(URLEncoder.encode(str, "UTF-8"));
        sb.append('=');
        sb.append(URLEncoder.encode(str2, "UTF-8"));
    }
}
