package Ib;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

/* JADX INFO: compiled from: DistanceConfigFetcher.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected String f3054a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected Exception f3055b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f3056c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f3057d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f3058e;

    public d(String str, String str2) {
        this.f3057d = str;
        this.f3058e = str2;
    }

    public Exception a() {
        return this.f3055b;
    }

    public int b() {
        return this.f3056c;
    }

    public String c() {
        return this.f3054a;
    }

    public void d() {
        URL url;
        HttpURLConnection httpURLConnection;
        SecurityException e10;
        IOException e11;
        FileNotFoundException e12;
        int i10;
        this.f3054a = null;
        String headerField = this.f3057d;
        StringBuilder sb2 = new StringBuilder();
        HttpURLConnection httpURLConnection2 = null;
        int i11 = 0;
        while (true) {
            if (i11 != 0) {
                Jb.d.a("DistanceConfigFetcher", "Following redirect from %s to %s", this.f3057d, httpURLConnection2.getHeaderField("Location"));
                headerField = httpURLConnection2.getHeaderField("Location");
            }
            i11++;
            this.f3056c = -1;
            try {
                url = new URL(headerField);
            } catch (Exception e13) {
                Jb.d.b("DistanceConfigFetcher", "Can't construct URL from: %s", this.f3057d);
                this.f3055b = e13;
                url = null;
            }
            if (url == null) {
                Jb.d.a("DistanceConfigFetcher", "URL is null.  Cannot make request", new Object[0]);
            } else {
                try {
                    httpURLConnection = (HttpURLConnection) url.openConnection();
                    try {
                        httpURLConnection.addRequestProperty("User-Agent", this.f3058e);
                        this.f3056c = httpURLConnection.getResponseCode();
                        Jb.d.a("DistanceConfigFetcher", "response code is %s", Integer.valueOf(httpURLConnection.getResponseCode()));
                    } catch (FileNotFoundException e14) {
                        e12 = e14;
                        Jb.d.g(e12, "DistanceConfigFetcher", "No data exists at \"+urlString", new Object[0]);
                        this.f3055b = e12;
                    } catch (IOException e15) {
                        e11 = e15;
                        Jb.d.g(e11, "DistanceConfigFetcher", "Can't reach server", new Object[0]);
                        this.f3055b = e11;
                    } catch (SecurityException e16) {
                        e10 = e16;
                        Jb.d.g(e10, "DistanceConfigFetcher", "Can't reach sever.  Have you added android.permission.INTERNET to your manifest?", new Object[0]);
                        this.f3055b = e10;
                    }
                } catch (FileNotFoundException e17) {
                    httpURLConnection = httpURLConnection2;
                    e12 = e17;
                } catch (IOException e18) {
                    httpURLConnection = httpURLConnection2;
                    e11 = e18;
                } catch (SecurityException e19) {
                    httpURLConnection = httpURLConnection2;
                    e10 = e19;
                }
                httpURLConnection2 = httpURLConnection;
            }
            if (i11 >= 10 || ((i10 = this.f3056c) != 302 && i10 != 301 && i10 != 303)) {
                break;
            }
        }
        if (this.f3055b != null) {
            return;
        }
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(httpURLConnection2.getInputStream()));
            while (true) {
                String line = bufferedReader.readLine();
                if (line == null) {
                    bufferedReader.close();
                    this.f3054a = sb2.toString();
                    return;
                }
                sb2.append(line);
            }
        } catch (Exception e20) {
            this.f3055b = e20;
            Jb.d.g(e20, "DistanceConfigFetcher", "error reading beacon data", new Object[0]);
        }
    }
}
