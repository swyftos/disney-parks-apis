package com.google.android.gms.internal.measurement;

import com.google.android.exoplayer2.extractor.ts.PsExtractor;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@17.4.4 */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
final class zzlf extends zzle {
    zzlf() {
    }

    @Override // com.google.android.gms.internal.measurement.zzle
    final int zza(int i, byte[] bArr, int i2, int i3) {
        int i4;
        long j;
        if ((i2 | i3 | (bArr.length - i3)) < 0) {
            throw new ArrayIndexOutOfBoundsException(String.format("Array length=%d, index=%d, limit=%d", Integer.valueOf(bArr.length), Integer.valueOf(i2), Integer.valueOf(i3)));
        }
        long j2 = i2;
        int i5 = (int) (((long) i3) - j2);
        byte b = 0;
        long j3 = 1;
        if (i5 >= 16) {
            long j4 = j2;
            i4 = 0;
            while (true) {
                if (i4 >= i5) {
                    i4 = i5;
                    break;
                }
                long j5 = j4 + 1;
                if (zzla.zza(bArr, j4) < 0) {
                    break;
                }
                i4++;
                j4 = j5;
            }
        } else {
            i4 = 0;
        }
        int i6 = i5 - i4;
        long j6 = j2 + ((long) i4);
        while (true) {
            byte bZza = b;
            while (i6 > 0) {
                long j7 = j6 + j3;
                bZza = zzla.zza(bArr, j6);
                if (bZza < 0) {
                    j6 = j7;
                    break;
                }
                i6--;
                j6 = j7;
            }
            if (i6 == 0) {
                return b;
            }
            int i7 = i6 - 1;
            if (bZza < -32) {
                if (i7 == 0) {
                    return bZza;
                }
                i6 -= 2;
                if (bZza >= -62) {
                    long j8 = j6 + j3;
                    if (zzla.zza(bArr, j6) <= -65) {
                        j = j3;
                        j6 = j8;
                    }
                }
                return -1;
            }
            if (bZza >= -16) {
                j = j3;
                if (i7 < 3) {
                    return zza(bArr, bZza, j6, i7);
                }
                i6 -= 4;
                long j9 = j6 + j;
                byte bZza2 = zzla.zza(bArr, j6);
                if (bZza2 <= -65 && (((bZza << 28) + (bZza2 + 112)) >> 30) == 0) {
                    long j10 = 2 + j6;
                    if (zzla.zza(bArr, j9) <= -65) {
                        j6 += 3;
                        if (zzla.zza(bArr, j10) > -65) {
                        }
                    }
                }
                return -1;
            }
            if (i7 < 2) {
                return zza(bArr, bZza, j6, i7);
            }
            i6 -= 3;
            j = j3;
            long j11 = j6 + j;
            byte bZza3 = zzla.zza(bArr, j6);
            if (bZza3 <= -65 && ((bZza != -32 || bZza3 >= -96) && (bZza != -19 || bZza3 < -96))) {
                j6 += 2;
                if (zzla.zza(bArr, j11) > -65) {
                }
            }
            return -1;
            j3 = j;
            b = 0;
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzle
    final String zza(byte[] bArr, int i, int i2) throws zzij {
        if ((i | i2 | ((bArr.length - i) - i2)) < 0) {
            throw new ArrayIndexOutOfBoundsException(String.format("buffer length=%d, index=%d, size=%d", Integer.valueOf(bArr.length), Integer.valueOf(i), Integer.valueOf(i2)));
        }
        int i3 = i + i2;
        char[] cArr = new char[i2];
        int i4 = 0;
        while (i < i3) {
            byte bZza = zzla.zza(bArr, i);
            if (!zzlb.zzd(bZza)) {
                break;
            }
            i++;
            zzlb.zzb(bZza, cArr, i4);
            i4++;
        }
        int i5 = i4;
        while (i < i3) {
            int i6 = i + 1;
            byte bZza2 = zzla.zza(bArr, i);
            if (zzlb.zzd(bZza2)) {
                int i7 = i5 + 1;
                zzlb.zzb(bZza2, cArr, i5);
                while (i6 < i3) {
                    byte bZza3 = zzla.zza(bArr, i6);
                    if (!zzlb.zzd(bZza3)) {
                        break;
                    }
                    i6++;
                    zzlb.zzb(bZza3, cArr, i7);
                    i7++;
                }
                i5 = i7;
                i = i6;
            } else if (zzlb.zze(bZza2)) {
                if (i6 >= i3) {
                    throw zzij.zzh();
                }
                i += 2;
                zzlb.zzb(bZza2, zzla.zza(bArr, i6), cArr, i5);
                i5++;
            } else if (zzlb.zzf(bZza2)) {
                if (i6 < i3 - 1) {
                    int i8 = i + 2;
                    i += 3;
                    zzlb.zzb(bZza2, zzla.zza(bArr, i6), zzla.zza(bArr, i8), cArr, i5);
                    i5++;
                } else {
                    throw zzij.zzh();
                }
            } else {
                if (i6 >= i3 - 2) {
                    throw zzij.zzh();
                }
                byte bZza4 = zzla.zza(bArr, i6);
                int i9 = i + 3;
                byte bZza5 = zzla.zza(bArr, i + 2);
                i += 4;
                zzlb.zzb(bZza2, bZza4, bZza5, zzla.zza(bArr, i9), cArr, i5);
                i5 += 2;
            }
        }
        return new String(cArr, 0, i5);
    }

    @Override // com.google.android.gms.internal.measurement.zzle
    final int zza(CharSequence charSequence, byte[] bArr, int i, int i2) {
        long j;
        long j2;
        long j3;
        int i3;
        char cCharAt;
        long j4 = i;
        long j5 = ((long) i2) + j4;
        int length = charSequence.length();
        if (length > i2 || bArr.length - i2 < i) {
            throw new ArrayIndexOutOfBoundsException(new StringBuilder(37).append("Failed writing ").append(charSequence.charAt(length - 1)).append(" at index ").append(i + i2).toString());
        }
        int i4 = 0;
        while (true) {
            j = 1;
            if (i4 >= length || (cCharAt = charSequence.charAt(i4)) >= 128) {
                break;
            }
            zzla.zza(bArr, j4, (byte) cCharAt);
            i4++;
            j4 = 1 + j4;
        }
        if (i4 == length) {
            return (int) j4;
        }
        while (i4 < length) {
            char cCharAt2 = charSequence.charAt(i4);
            if (cCharAt2 < 128 && j4 < j5) {
                zzla.zza(bArr, j4, (byte) cCharAt2);
                j3 = j5;
                j2 = j;
                j4 += j;
            } else if (cCharAt2 >= 2048 || j4 > j5 - 2) {
                j2 = j;
                if ((cCharAt2 >= 55296 && 57343 >= cCharAt2) || j4 > j5 - 3) {
                    j3 = j5;
                    if (j4 <= j3 - 4) {
                        int i5 = i4 + 1;
                        if (i5 != length) {
                            char cCharAt3 = charSequence.charAt(i5);
                            if (Character.isSurrogatePair(cCharAt2, cCharAt3)) {
                                int codePoint = Character.toCodePoint(cCharAt2, cCharAt3);
                                zzla.zza(bArr, j4, (byte) ((codePoint >>> 18) | PsExtractor.VIDEO_STREAM_MASK));
                                zzla.zza(bArr, j4 + j2, (byte) (((codePoint >>> 12) & 63) | 128));
                                long j6 = j4 + 3;
                                zzla.zza(bArr, j4 + 2, (byte) (((codePoint >>> 6) & 63) | 128));
                                j4 += 4;
                                zzla.zza(bArr, j6, (byte) ((codePoint & 63) | 128));
                                i4 = i5;
                            } else {
                                i4 = i5;
                            }
                        }
                        throw new zzlg(i4 - 1, length);
                    }
                    if (55296 <= cCharAt2 && cCharAt2 <= 57343 && ((i3 = i4 + 1) == length || !Character.isSurrogatePair(cCharAt2, charSequence.charAt(i3)))) {
                        throw new zzlg(i4, length);
                    }
                    throw new ArrayIndexOutOfBoundsException(new StringBuilder(46).append("Failed writing ").append(cCharAt2).append(" at index ").append(j4).toString());
                }
                zzla.zza(bArr, j4, (byte) ((cCharAt2 >>> '\f') | 480));
                long j7 = j4 + 2;
                j3 = j5;
                zzla.zza(bArr, j4 + j2, (byte) (((cCharAt2 >>> 6) & 63) | 128));
                j4 += 3;
                zzla.zza(bArr, j7, (byte) ((cCharAt2 & '?') | 128));
            } else {
                j2 = j;
                long j8 = j4 + j2;
                zzla.zza(bArr, j4, (byte) ((cCharAt2 >>> 6) | 960));
                j4 += 2;
                zzla.zza(bArr, j8, (byte) ((cCharAt2 & '?') | 128));
                j3 = j5;
            }
            i4++;
            j = j2;
            j5 = j3;
        }
        return (int) j4;
    }

    private static int zza(byte[] bArr, int i, long j, int i2) {
        if (i2 == 0) {
            return zzlc.zzb(i);
        }
        if (i2 == 1) {
            return zzlc.zzb(i, zzla.zza(bArr, j));
        }
        if (i2 == 2) {
            return zzlc.zzb(i, zzla.zza(bArr, j), zzla.zza(bArr, j + 1));
        }
        throw new AssertionError();
    }
}
