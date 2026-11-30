package com.disney.wdpro.support.sorter;

import android.text.Html;
import com.google.common.collect.ComparisonChain;
import com.google.common.collect.Ordering;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.text.Collator;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public final class SimplifiedChineseSorter {
    private static final String REGEX_CHINESE = "[A-Za-z0-9\"“”]+.*";
    private static final String SORTINGREGEX = "[^\\p{L}\\p{N}]+|^(The|A|An)\\b";
    private static final Collator stringComparator = Collator.getInstance(Locale.SIMPLIFIED_CHINESE);

    static class DefualtSortStringProvider<T> implements SortStringProvider<T> {
        private Object orderBy;

        DefualtSortStringProvider(Object obj) {
            this.orderBy = obj;
        }

        @Override // com.disney.wdpro.support.sorter.SimplifiedChineseSorter.SortStringProvider
        public String getSortString(T t) {
            try {
                Object obj = this.orderBy;
                if (obj instanceof Field) {
                    return (String) ((Field) obj).get(t);
                }
                return obj instanceof Method ? (String) ((Method) obj).invoke(t, null) : "";
            } catch (Exception unused) {
                return "";
            }
        }
    }

    public interface SortStringProvider<T> {
        String getSortString(T t);
    }

    private SimplifiedChineseSorter() {
        throw new UnsupportedOperationException("Not instantiable class.");
    }

    public static String format(String str, boolean z) {
        Pattern patternCompile = Pattern.compile(SORTINGREGEX, 2);
        if (str == null) {
            return "";
        }
        return z ? patternCompile.matcher(Html.fromHtml(str).toString().trim()).replaceAll("").toLowerCase() : patternCompile.matcher(Html.fromHtml(str).toString().trim()).replaceAll("");
    }

    public static String formatIgnoreCase(String str) {
        return format(str, true);
    }

    public static Collator getChineseStringComparator() {
        return stringComparator;
    }

    private static <T> Comparator<T> getSortComparator(final SortStringProvider<T> sortStringProvider, final boolean z) {
        return new Comparator<T>() { // from class: com.disney.wdpro.support.sorter.SimplifiedChineseSorter.3
            @Override // java.util.Comparator
            public int compare(T t, T t2) {
                String str = SimplifiedChineseSorter.format(sortStringProvider.getSortString(t), z);
                String str2 = SimplifiedChineseSorter.format(sortStringProvider.getSortString(t2), z);
                return (SimplifiedChineseSorter.isChineseCharStart(str) && SimplifiedChineseSorter.isChineseCharStart(str2)) ? SimplifiedChineseSorter.stringComparator.compare(str, str2) : ComparisonChain.start().compareTrueFirst(SimplifiedChineseSorter.isChineseCharStart(str), SimplifiedChineseSorter.isChineseCharStart(str2)).compare(str, str2, Ordering.natural().nullsFirst()).result();
            }
        };
    }

    public static <T> Comparator<T> getSortComparatorByFieldAnnotation(Class cls, boolean z) {
        return getSortComparator(new DefualtSortStringProvider(getSortStringField(cls)), z);
    }

    public static <T> Comparator<T> getSortComparatorByFieldName(Class cls, String str, boolean z) {
        return getSortComparator(new DefualtSortStringProvider(getSortStringField(cls, str)), z);
    }

    public static <T> Comparator<T> getSortComparatorByProvider(SortStringProvider<T> sortStringProvider, boolean z) {
        return getSortComparator(sortStringProvider, z);
    }

    private static <T> Field getSortStringField(Class<T> cls) {
        Field[] declaredFields = cls.getDeclaredFields();
        if (declaredFields != null) {
            for (Field field : declaredFields) {
                if (field.isAnnotationPresent(SortString.class) && field.getType() == String.class) {
                    field.setAccessible(true);
                    return field;
                }
            }
        }
        Class<? super T> superclass = cls.getSuperclass();
        if (superclass == null || superclass.equals(Object.class)) {
            throw new RuntimeException("The model doesn't have a @SortString field or the type of @SortString field is not a String");
        }
        return getSortStringField(superclass);
    }

    private static <T> Field getSortStringField(Class<T> cls, String str) {
        try {
            Field declaredField = cls.getDeclaredField(str);
            if (declaredField != null && declaredField.getType() == String.class) {
                declaredField.setAccessible(true);
                return declaredField;
            }
            Class<? super T> superclass = cls.getSuperclass();
            if (superclass != null && !superclass.equals(Object.class)) {
                return getSortStringField(superclass, str);
            }
            throw new RuntimeException("The model doesn't have a field named " + str);
        } catch (NoSuchFieldException unused) {
            Class<? super T> superclass2 = cls.getSuperclass();
            if (superclass2 != null && !superclass2.equals(Object.class)) {
                return getSortStringField(superclass2, str);
            }
            throw new RuntimeException("The model doesn't have a field named " + str);
        } catch (Throwable unused2) {
            Class<? super T> superclass3 = cls.getSuperclass();
            if (superclass3 != null && !superclass3.equals(Object.class)) {
                return getSortStringField(superclass3, str);
            }
            throw new RuntimeException("The model doesn't have a field named " + str);
        }
    }

    public static boolean isChineseCharStart(String str) {
        return (str == null || str.matches(REGEX_CHINESE)) ? false : true;
    }

    public static <T> List<T> sortByFieldAnnotation(List<T> list, boolean z) {
        return (list == null || list.size() <= 0) ? list : sortList(list, new DefualtSortStringProvider(getSortStringField(list.get(0).getClass())), z);
    }

    public static <T> List<T> sortByFieldName(List<T> list, String str, boolean z) {
        return (list == null || list.size() <= 0) ? list : sortList(list, new DefualtSortStringProvider(getSortStringField(list.get(0).getClass(), str)), z);
    }

    public static <T> List<T> sortByProvider(List<T> list, SortStringProvider<T> sortStringProvider, boolean z) {
        return (list == null || list.size() <= 0) ? list : sortList(list, sortStringProvider, z);
    }

    private static <T> List<T> sortList(List<T> list, final SortStringProvider<T> sortStringProvider, final boolean z) {
        if (sortStringProvider == null) {
            return list;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (T t : list) {
            if (isChineseCharStart(format(sortStringProvider.getSortString(t), z))) {
                arrayList.add(t);
            } else {
                arrayList2.add(t);
            }
        }
        List<T> listSortedCopy = Ordering.from(new Comparator<T>() { // from class: com.disney.wdpro.support.sorter.SimplifiedChineseSorter.1
            @Override // java.util.Comparator
            public int compare(T t2, T t3) {
                return SimplifiedChineseSorter.stringComparator.compare(SimplifiedChineseSorter.format(sortStringProvider.getSortString(t2), z), SimplifiedChineseSorter.format(sortStringProvider.getSortString(t3), z));
            }
        }).sortedCopy(arrayList);
        listSortedCopy.addAll(Ordering.from(new Comparator<T>() { // from class: com.disney.wdpro.support.sorter.SimplifiedChineseSorter.2
            @Override // java.util.Comparator
            public int compare(T t2, T t3) {
                return SimplifiedChineseSorter.format(sortStringProvider.getSortString(t2), z).compareTo(SimplifiedChineseSorter.format(sortStringProvider.getSortString(t3), z));
            }
        }).sortedCopy(arrayList2));
        return listSortedCopy;
    }
}
