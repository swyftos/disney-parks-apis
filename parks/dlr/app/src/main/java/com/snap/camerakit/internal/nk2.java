package com.snap.camerakit.internal;

import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.venuenext.vncoredata.utils.Utils;
import com.wdpr.ee.ra.rahybrid.util.Constants;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
@Instrumented
public abstract class nk2 {
    public static final String[] a = {"Blues", "Classic Rock", "Country", "Dance", "Disco", "Funk", "Grunge", "Hip-Hop", "Jazz", "Metal", "New Age", "Oldies", "Other", "Pop", "R&B", "Rap", "Reggae", "Rock", "Techno", "Industrial", "Alternative", "Ska", "Death Metal", "Pranks", "Soundtrack", "Euro-Techno", "Ambient", "Trip-Hop", "Vocal", "Jazz+Funk", "Fusion", "Trance", "Classical", "Instrumental", "Acid", "House", "Game", "Sound Clip", "Gospel", "Noise", "AlternRock", "Bass", "Soul", "Punk", "Space", "Meditative", "Instrumental Pop", "Instrumental Rock", "Ethnic", "Gothic", "Darkwave", "Techno-Industrial", "Electronic", "Pop-Folk", "Eurodance", "Dream", "Southern Rock", "Comedy", "Cult", "Gangsta", "Top 40", "Christian Rap", "Pop/Funk", "Jungle", "Native American", "Cabaret", "New Wave", "Psychadelic", "Rave", "Showtunes", "Trailer", "Lo-Fi", "Tribal", "Acid Punk", "Acid Jazz", "Polka", "Retro", "Musical", "Rock & Roll", "Hard Rock", "Folk", "Folk-Rock", "National Folk", "Swing", "Fast Fusion", "Bebob", "Latin", "Revival", "Celtic", "Bluegrass", "Avantgarde", "Gothic Rock", "Progressive Rock", "Psychedelic Rock", "Symphonic Rock", "Slow Rock", "Big Band", "Chorus", "Easy Listening", "Acoustic", "Humour", "Speech", "Chanson", "Opera", "Chamber Music", "Sonata", "Symphony", "Booty Bass", "Primus", "Porn Groove", "Satire", "Slow Jam", "Club", "Tango", "Samba", "Folklore", "Ballad", "Power Ballad", "Rhythmic Soul", "Freestyle", "Duet", "Punk Rock", "Drum Solo", "A capella", "Euro-House", "Dance Hall", "Goa", "Drum & Bass", "Club-House", "Hardcore", "Terror", "Indie", "BritPop", "Afro-Punk", "Polsk Punk", "Beat", "Christian Gangsta Rap", "Heavy Metal", "Black Metal", "Crossover", "Contemporary Christian", "Christian Rock", "Merengue", "Salsa", "Thrash Metal", "Anime", "Jpop", "Synthpop", "Abstract", "Art Rock", "Baroque", "Bhangra", "Big beat", "Breakbeat", "Chillout", "Downtempo", "Dub", "EBM", "Eclectic", "Electro", "Electroclash", "Emo", "Experimental", "Garage", "Global", "IDM", "Illbient", "Industro-Goth", "Jam Band", "Krautrock", "Leftfield", "Lounge", "Math Rock", "New Romantic", "Nu-Breakz", "Post-Punk", "Post-Rock", "Psytrance", "Shoegaze", "Space Rock", "Trop Rock", "World Music", "Neoclassical", "Audiobook", "Audio theatre", "Neue Deutsche Welle", "Podcast", "Indie-Rock", "G-Funk", "Dubstep", "Garage Rock", "Psybient"};

    public static cs2 a(int i, String str, t70 t70Var, boolean z, boolean z2) {
        int iMin;
        t70Var.l(t70Var.b + 4);
        if (t70Var.a() == 1684108385) {
            t70Var.l(t70Var.b + 8);
            iMin = t70Var.p();
        } else {
            LogInstrumentation.w("MetadataUtil", "Failed to parse uint8 attribute value");
            iMin = -1;
        }
        if (z2) {
            iMin = Math.min(1, iMin);
        }
        if (iMin >= 0) {
            return z ? new nh5(str, null, Integer.toString(iMin)) : new l20("und", str, Integer.toString(iMin));
        }
        LogInstrumentation.w("MetadataUtil", "Failed to parse uint8 attribute: " + y01.a(i));
        return null;
    }

    public static l20 b(int i, t70 t70Var) {
        int iA = t70Var.a();
        if (t70Var.a() == 1684108385) {
            t70Var.l(t70Var.b + 8);
            String strF = t70Var.f(iA - 16);
            return new l20("und", strF, strF);
        }
        LogInstrumentation.w("MetadataUtil", "Failed to parse comment attribute: " + y01.a(i));
        return null;
    }

    public static nh5 c(int i, t70 t70Var, String str) {
        int iA = t70Var.a();
        if (t70Var.a() == 1684108385 && iA >= 22) {
            t70Var.l(t70Var.b + 10);
            int iU = t70Var.u();
            if (iU > 0) {
                String strA = ue5.a(iU, Utils.Str.EMPTY_STRING);
                int iU2 = t70Var.u();
                if (iU2 > 0) {
                    strA = strA + Constants.SEPARATOR + iU2;
                }
                return new nh5(str, null, strA);
            }
        }
        LogInstrumentation.w("MetadataUtil", "Failed to parse index/count attribute: " + y01.a(i));
        return null;
    }

    public static z4 d(t70 t70Var) {
        String str;
        int iA = t70Var.a();
        if (t70Var.a() != 1684108385) {
            LogInstrumentation.w("MetadataUtil", "Failed to parse cover art attribute");
            return null;
        }
        int iA2 = t70Var.a() & 16777215;
        if (iA2 == 13) {
            str = "image/jpeg";
        } else {
            str = iA2 == 14 ? "image/png" : null;
        }
        if (str == null) {
            LogInstrumentation.w("MetadataUtil", "Unrecognized cover art flags: " + iA2);
            return null;
        }
        t70Var.l(t70Var.b + 4);
        int i = iA - 16;
        byte[] bArr = new byte[i];
        t70Var.d(bArr, 0, i);
        return new z4(str, null, 3, bArr);
    }

    public static fv2 e(int i, t70 t70Var) {
        String strF = null;
        String strF2 = null;
        int i2 = -1;
        int i3 = -1;
        while (true) {
            int i4 = t70Var.b;
            if (i4 >= i) {
                break;
            }
            int iA = t70Var.a();
            int iA2 = t70Var.a();
            t70Var.l(t70Var.b + 4);
            if (iA2 == 1835360622) {
                strF = t70Var.f(iA - 12);
            } else if (iA2 == 1851878757) {
                strF2 = t70Var.f(iA - 12);
            } else {
                if (iA2 == 1684108385) {
                    i2 = i4;
                    i3 = iA;
                }
                t70Var.l(t70Var.b + (iA - 12));
            }
        }
        if (strF == null || strF2 == null || i2 == -1) {
            return null;
        }
        t70Var.l(i2);
        t70Var.l(t70Var.b + 16);
        return new fv2(strF, strF2, t70Var.f(i3 - 16));
    }

    public static nh5 f(int i, t70 t70Var, String str) {
        int iA = t70Var.a();
        if (t70Var.a() == 1684108385) {
            t70Var.l(t70Var.b + 8);
            return new nh5(str, null, t70Var.f(iA - 16));
        }
        LogInstrumentation.w("MetadataUtil", "Failed to parse text attribute: " + y01.a(i));
        return null;
    }
}
