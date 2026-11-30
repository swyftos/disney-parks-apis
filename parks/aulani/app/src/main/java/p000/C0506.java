package p000;

import com.assaabloy.seos.access.apdu.ApduResult;
import com.assaabloy.seos.access.apdu.StatusWord;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.όόϕόϕόό, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public class C0506 {

    /* JADX INFO: renamed from: щ0449щщщщ0449, reason: contains not printable characters */
    private final StatusWord f235304490449;

    /* JADX INFO: renamed from: щщ0449щщщ0449, reason: contains not printable characters */
    private final EnumC0507 f235404490449;

    /* JADX INFO: renamed from: щщщщщщ0449, reason: contains not printable characters */
    private final List<ApduResult> f23550449;

    /* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.όόϕόϕόό$όϕϕόϕόό, reason: contains not printable characters */
    public enum EnumC0507 {
        f2356044904490449,
        f235804490449
    }

    public C0506(List<ApduResult> list) {
        this(list, null, null);
    }

    public C0506(List<ApduResult> list, StatusWord statusWord) {
        this(list, statusWord, null);
    }

    public C0506(List<ApduResult> list, StatusWord statusWord, EnumC0507 enumC0507) {
        this.f23550449 = list;
        this.f235304490449 = statusWord;
        if (enumC0507 != null || statusWord == null || statusWord == StatusWord.NO_ERROR) {
            this.f235404490449 = enumC0507;
        } else {
            this.f235404490449 = EnumC0507.f2356044904490449;
        }
    }

    /* JADX INFO: renamed from: Ѭ046C046C046CѬѬ046C, reason: contains not printable characters */
    private String m1932046C046C046C046C(List<ApduResult> list) {
        StringBuilder sb = new StringBuilder(C0441.m1559040F040F040F("G", (char) (C0419.m1520046D046D046D() ^ 402053525), (char) (C0421.m1523046D046D046D046D() ^ (-2116079828))));
        Iterator<ApduResult> it = list.iterator();
        while (it.hasNext()) {
            sb.append(it.next().toHexString()).append(',');
        }
        sb.delete(sb.length() - 1, sb.length());
        sb.append(']');
        return sb.toString();
    }

    /* JADX INFO: renamed from: Ѭ046CѬ046CѬѬ046C, reason: contains not printable characters */
    public boolean m1933046C046C046C() {
        if (this.f235404490449 != null) {
            return true;
        }
        StatusWord statusWord = this.f235304490449;
        return (statusWord == null || statusWord == StatusWord.NO_ERROR) ? false : true;
    }

    /* JADX INFO: renamed from: ѬѬ046C046CѬѬ046C, reason: contains not printable characters */
    public boolean m1934046C046C046C() {
        EnumC0507 enumC0507 = this.f235404490449;
        return enumC0507 != null && enumC0507 == EnumC0507.f235804490449;
    }

    /* JADX INFO: renamed from: ѬѬѬ046CѬѬ046C, reason: contains not printable characters */
    public List<String> m1935046C046C() {
        ArrayList arrayList = new ArrayList();
        Iterator<ApduResult> it = this.f23550449.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().toHexString());
        }
        return arrayList;
    }
}
