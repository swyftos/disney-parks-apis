package com.google.android.play.core.assetpacks;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.io.SequenceInputStream;
import java.lang.reflect.InvocationTargetException;
import java.util.zip.GZIPInputStream;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
final class h1 {
    private static final xa0.h0 g = new xa0.h0("ExtractChunkTaskHandler");
    private final byte[] a = new byte[8192];
    private final n0 b;
    private final q1 c;
    private final c3 d;
    private final xa0.r e;
    private final xa0.r f;

    h1(n0 n0Var, xa0.r rVar, xa0.r rVar2, q1 q1Var, c3 c3Var) {
        this.b = n0Var;
        this.e = rVar;
        this.f = rVar2;
        this.c = q1Var;
        this.d = c3Var;
    }

    private final File b(g1 g1Var) {
        File fileD = this.b.D(g1Var.b, g1Var.c, g1Var.d, g1Var.f);
        if (!fileD.exists()) {
            fileD.mkdirs();
        }
        return fileD;
    }

    /* JADX WARN: Code duplicated, block: B:49:0x0165  */
    public final void a(g1 g1Var) throws IllegalAccessException, InvocationTargetException {
        InputStream sequenceInputStream;
        u3 u3VarB;
        File fileC;
        long length;
        int iMin;
        int iMax;
        n0 n0Var = this.b;
        String str = g1Var.b;
        int i = g1Var.c;
        long j = g1Var.d;
        String str2 = g1Var.f;
        o3 o3Var = new o3(n0Var, str, i, j, str2);
        File fileC2 = n0Var.C(str, i, j, str2);
        if (!fileC2.exists()) {
            fileC2.mkdirs();
        }
        try {
            InputStream inputStream = g1Var.l;
            InputStream gZIPInputStream = g1Var.g != 1 ? inputStream : new GZIPInputStream(inputStream, 8192);
            try {
                if (g1Var.h > 0) {
                    n3 n3VarB = o3Var.b();
                    int iB = n3VarB.b();
                    int i2 = g1Var.h;
                    if (iB != i2 - 1) {
                        throw new m1(String.format("Trying to resume with chunk number %s when previously processed chunk was number %s.", Integer.valueOf(i2), Integer.valueOf(n3VarB.b())), g1Var.a);
                    }
                    int iA = n3VarB.a();
                    if (iA == 1) {
                        g.a("Resuming zip entry from last chunk during file %s.", n3VarB.e());
                        File file = new File(n3VarB.e());
                        if (!file.exists()) {
                            throw new m1("Partial file specified in checkpoint does not exist. Corrupt directory.", g1Var.a);
                        }
                        RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
                        randomAccessFile.seek(n3VarB.c());
                        long jD = n3VarB.d();
                        do {
                            iMin = (int) Math.min(jD, 8192L);
                            iMax = Math.max(gZIPInputStream.read(this.a, 0, iMin), 0);
                            if (iMax > 0) {
                                randomAccessFile.write(this.a, 0, iMax);
                            }
                            jD -= (long) iMax;
                            if (jD <= 0) {
                                break;
                            }
                        } while (iMax > 0);
                        long length2 = randomAccessFile.length();
                        randomAccessFile.close();
                        if (iMax != iMin) {
                            g.a("Chunk has ended while resuming the previous chunks file content.", new Object[0]);
                            o3Var.g(file.getCanonicalPath(), length2, jD, g1Var.h);
                        } else {
                            sequenceInputStream = gZIPInputStream;
                        }
                    } else if (iA == 2) {
                        g.a("Resuming zip entry from last chunk during local file header.", new Object[0]);
                        File fileA = this.b.A(g1Var.b, g1Var.c, g1Var.d, g1Var.f);
                        if (!fileA.exists()) {
                            throw new m1("Checkpoint extension file not found.", g1Var.a);
                        }
                        sequenceInputStream = new SequenceInputStream(new FileInputStream(fileA), gZIPInputStream);
                    } else {
                        if (iA != 3) {
                            throw new m1(String.format("Slice checkpoint file corrupt. Unexpected FileExtractionStatus %s.", Integer.valueOf(n3VarB.a())), g1Var.a);
                        }
                        g.a("Resuming central directory from last chunk.", new Object[0]);
                        o3Var.d(gZIPInputStream, n3VarB.c());
                        if (!g1Var.a()) {
                            throw new m1("Chunk has ended twice during central directory. This should not be possible with chunk sizes of 50MB.", g1Var.a);
                        }
                    }
                    sequenceInputStream = null;
                } else {
                    sequenceInputStream = gZIPInputStream;
                }
                if (sequenceInputStream != null) {
                    z0 z0Var = new z0(sequenceInputStream);
                    File fileB = b(g1Var);
                    do {
                        u3VarB = z0Var.b();
                        if (!u3VarB.e() && !z0Var.f()) {
                            if (!u3VarB.h() || u3VarB.g()) {
                                o3Var.k(u3VarB.f(), z0Var);
                            } else {
                                o3Var.j(u3VarB.f());
                                File file2 = new File(fileB, u3VarB.c());
                                file2.getParentFile().mkdirs();
                                FileOutputStream fileOutputStream = new FileOutputStream(file2);
                                int i3 = z0Var.read(this.a, 0, 8192);
                                while (i3 > 0) {
                                    fileOutputStream.write(this.a, 0, i3);
                                    i3 = z0Var.read(this.a, 0, 8192);
                                }
                                fileOutputStream.close();
                            }
                        }
                        if (z0Var.i()) {
                            break;
                        }
                    } while (!z0Var.f());
                    if (z0Var.f()) {
                        g.a("Writing central directory metadata.", new Object[0]);
                        o3Var.k(u3VarB.f(), sequenceInputStream);
                    }
                    if (!g1Var.a()) {
                        if (u3VarB.e()) {
                            g.a("Writing slice checkpoint for partial local file header.", new Object[0]);
                            o3Var.h(u3VarB.f(), g1Var.h);
                        } else if (z0Var.f()) {
                            g.a("Writing slice checkpoint for central directory.", new Object[0]);
                            o3Var.f(g1Var.h);
                        } else {
                            if (u3VarB.a() == 0) {
                                g.a("Writing slice checkpoint for partial file.", new Object[0]);
                                fileC = new File(b(g1Var), u3VarB.c());
                                length = u3VarB.b() - z0Var.a();
                                if (fileC.length() != length) {
                                    throw new m1("Partial file is of unexpected size.");
                                }
                            } else {
                                g.a("Writing slice checkpoint for partial unextractable file.", new Object[0]);
                                fileC = o3Var.c();
                                length = fileC.length();
                            }
                            o3Var.g(fileC.getCanonicalPath(), length, z0Var.a(), g1Var.h);
                        }
                    }
                }
                gZIPInputStream.close();
                if (g1Var.a()) {
                    try {
                        o3Var.i(g1Var.h);
                    } catch (IOException e) {
                        g.b("Writing extraction finished checkpoint failed with %s.", e.getMessage());
                        throw new m1("Writing extraction finished checkpoint failed.", e, g1Var.a);
                    }
                }
                g.d("Extraction finished for chunk %s of slice %s of pack %s of session %s.", Integer.valueOf(g1Var.h), g1Var.f, g1Var.b, Integer.valueOf(g1Var.a));
                ((j4) this.e.a()).i(g1Var.a, g1Var.b, g1Var.f, g1Var.h);
                try {
                    g1Var.l.close();
                } catch (IOException unused) {
                    g.e("Could not close file for chunk %s of slice %s of pack %s.", Integer.valueOf(g1Var.h), g1Var.f, g1Var.b);
                }
                if (g1Var.k == 3) {
                    h0 h0Var = (h0) this.f.a();
                    String str3 = g1Var.b;
                    long j2 = g1Var.j;
                    h0Var.j(AssetPackState.a(str3, 3, 0, j2, j2, this.c.b(str3, g1Var), 1, g1Var.e, this.d.a(g1Var.b)));
                }
            } catch (Throwable th) {
                try {
                    gZIPInputStream.close();
                    throw th;
                } catch (Throwable th2) {
                    try {
                        Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                        throw th;
                    } catch (Exception unused2) {
                        throw th;
                    }
                }
            }
        } catch (IOException e2) {
            g.b("IOException during extraction %s.", e2.getMessage());
            throw new m1(String.format("Error extracting chunk %s of slice %s of pack %s of session %s.", Integer.valueOf(g1Var.h), g1Var.f, g1Var.b, Integer.valueOf(g1Var.a)), e2, g1Var.a);
        }
    }
}
