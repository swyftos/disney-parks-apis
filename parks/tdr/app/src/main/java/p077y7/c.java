package p077y7;

import D8.s;
import D8.w;
import G9.z;
import I8.q0;
import I8.r0;
import O8.l;
import S9.o;
import U7.m;
import V8.u;
import W8.d0;
import W8.e1;
import W8.j;
import W8.w1;
import W8.z0;
import android.app.Application;
import android.content.Context;
import ca.t;
import dagger.android.DispatchingAndroidInjector;
import e9.n0;
import ga.n;
import ia.c1;
import ia.j1;
import ia.l0;
import ia.o1;
import java.util.Map;
import jp.tokyodisneyresort.portalapp.OlcApplication;
import jp.tokyodisneyresort.portalapp.di.modules.A4;
import jp.tokyodisneyresort.portalapp.di.modules.A5;
import jp.tokyodisneyresort.portalapp.di.modules.A6;
import jp.tokyodisneyresort.portalapp.di.modules.A7;
import jp.tokyodisneyresort.portalapp.di.modules.B4;
import jp.tokyodisneyresort.portalapp.di.modules.B5;
import jp.tokyodisneyresort.portalapp.di.modules.B6;
import jp.tokyodisneyresort.portalapp.di.modules.B7;
import jp.tokyodisneyresort.portalapp.di.modules.C1641a0;
import jp.tokyodisneyresort.portalapp.di.modules.C1642a1;
import jp.tokyodisneyresort.portalapp.di.modules.C1643a2;
import jp.tokyodisneyresort.portalapp.di.modules.C1644a3;
import jp.tokyodisneyresort.portalapp.di.modules.C1645a4;
import jp.tokyodisneyresort.portalapp.di.modules.C1646a5;
import jp.tokyodisneyresort.portalapp.di.modules.C1647a6;
import jp.tokyodisneyresort.portalapp.di.modules.C1649b;
import jp.tokyodisneyresort.portalapp.di.modules.C1650b0;
import jp.tokyodisneyresort.portalapp.di.modules.C1651b1;
import jp.tokyodisneyresort.portalapp.di.modules.C1652b2;
import jp.tokyodisneyresort.portalapp.di.modules.C1653b3;
import jp.tokyodisneyresort.portalapp.di.modules.C1654b4;
import jp.tokyodisneyresort.portalapp.di.modules.C1655b5;
import jp.tokyodisneyresort.portalapp.di.modules.C1658c;
import jp.tokyodisneyresort.portalapp.di.modules.C1659c0;
import jp.tokyodisneyresort.portalapp.di.modules.C1660c1;
import jp.tokyodisneyresort.portalapp.di.modules.C1661c2;
import jp.tokyodisneyresort.portalapp.di.modules.C1662c3;
import jp.tokyodisneyresort.portalapp.di.modules.C1663c4;
import jp.tokyodisneyresort.portalapp.di.modules.C1664c5;
import jp.tokyodisneyresort.portalapp.di.modules.C1667d;
import jp.tokyodisneyresort.portalapp.di.modules.C1668d0;
import jp.tokyodisneyresort.portalapp.di.modules.C1669d1;
import jp.tokyodisneyresort.portalapp.di.modules.C1670d2;
import jp.tokyodisneyresort.portalapp.di.modules.C1671d3;
import jp.tokyodisneyresort.portalapp.di.modules.C1672d4;
import jp.tokyodisneyresort.portalapp.di.modules.C1673d5;
import jp.tokyodisneyresort.portalapp.di.modules.C1676e;
import jp.tokyodisneyresort.portalapp.di.modules.C1677e0;
import jp.tokyodisneyresort.portalapp.di.modules.C1678e1;
import jp.tokyodisneyresort.portalapp.di.modules.C1679e2;
import jp.tokyodisneyresort.portalapp.di.modules.C1680e3;
import jp.tokyodisneyresort.portalapp.di.modules.C1685f;
import jp.tokyodisneyresort.portalapp.di.modules.C1686f0;
import jp.tokyodisneyresort.portalapp.di.modules.C1687f1;
import jp.tokyodisneyresort.portalapp.di.modules.C1688f2;
import jp.tokyodisneyresort.portalapp.di.modules.C1689f3;
import jp.tokyodisneyresort.portalapp.di.modules.C1694g;
import jp.tokyodisneyresort.portalapp.di.modules.C1695g0;
import jp.tokyodisneyresort.portalapp.di.modules.C1696g1;
import jp.tokyodisneyresort.portalapp.di.modules.C1697g2;
import jp.tokyodisneyresort.portalapp.di.modules.C1698g3;
import jp.tokyodisneyresort.portalapp.di.modules.C1703h;
import jp.tokyodisneyresort.portalapp.di.modules.C1704h0;
import jp.tokyodisneyresort.portalapp.di.modules.C1705h1;
import jp.tokyodisneyresort.portalapp.di.modules.C1706h2;
import jp.tokyodisneyresort.portalapp.di.modules.C1707h3;
import jp.tokyodisneyresort.portalapp.di.modules.C1712i;
import jp.tokyodisneyresort.portalapp.di.modules.C1713i0;
import jp.tokyodisneyresort.portalapp.di.modules.C1714i1;
import jp.tokyodisneyresort.portalapp.di.modules.C1715i2;
import jp.tokyodisneyresort.portalapp.di.modules.C1716i3;
import jp.tokyodisneyresort.portalapp.di.modules.C1719i6;
import jp.tokyodisneyresort.portalapp.di.modules.C1721j;
import jp.tokyodisneyresort.portalapp.di.modules.C1722j0;
import jp.tokyodisneyresort.portalapp.di.modules.C1728j6;
import jp.tokyodisneyresort.portalapp.di.modules.C1730k;
import jp.tokyodisneyresort.portalapp.di.modules.C1731k0;
import jp.tokyodisneyresort.portalapp.di.modules.C1734k3;
import jp.tokyodisneyresort.portalapp.di.modules.C1737k6;
import jp.tokyodisneyresort.portalapp.di.modules.C1739l;
import jp.tokyodisneyresort.portalapp.di.modules.C1740l0;
import jp.tokyodisneyresort.portalapp.di.modules.C1743l3;
import jp.tokyodisneyresort.portalapp.di.modules.C1746l6;
import jp.tokyodisneyresort.portalapp.di.modules.C1748m;
import jp.tokyodisneyresort.portalapp.di.modules.C1749m0;
import jp.tokyodisneyresort.portalapp.di.modules.C1751m2;
import jp.tokyodisneyresort.portalapp.di.modules.C1752m3;
import jp.tokyodisneyresort.portalapp.di.modules.C1755m6;
import jp.tokyodisneyresort.portalapp.di.modules.C1757n;
import jp.tokyodisneyresort.portalapp.di.modules.C1758n0;
import jp.tokyodisneyresort.portalapp.di.modules.C1761n3;
import jp.tokyodisneyresort.portalapp.di.modules.C1764n6;
import jp.tokyodisneyresort.portalapp.di.modules.C1766o;
import jp.tokyodisneyresort.portalapp.di.modules.C1767o0;
import jp.tokyodisneyresort.portalapp.di.modules.C1769o2;
import jp.tokyodisneyresort.portalapp.di.modules.C1770o3;
import jp.tokyodisneyresort.portalapp.di.modules.C1771o4;
import jp.tokyodisneyresort.portalapp.di.modules.C1773o6;
import jp.tokyodisneyresort.portalapp.di.modules.C1774o7;
import jp.tokyodisneyresort.portalapp.di.modules.C1775p;
import jp.tokyodisneyresort.portalapp.di.modules.C1776p0;
import jp.tokyodisneyresort.portalapp.di.modules.C1778p2;
import jp.tokyodisneyresort.portalapp.di.modules.C1779p3;
import jp.tokyodisneyresort.portalapp.di.modules.C1780p4;
import jp.tokyodisneyresort.portalapp.di.modules.C1782p6;
import jp.tokyodisneyresort.portalapp.di.modules.C1783p7;
import jp.tokyodisneyresort.portalapp.di.modules.C1784q;
import jp.tokyodisneyresort.portalapp.di.modules.C1785q0;
import jp.tokyodisneyresort.portalapp.di.modules.C1787q2;
import jp.tokyodisneyresort.portalapp.di.modules.C1788q3;
import jp.tokyodisneyresort.portalapp.di.modules.C1789q4;
import jp.tokyodisneyresort.portalapp.di.modules.C1790q5;
import jp.tokyodisneyresort.portalapp.di.modules.C1791q6;
import jp.tokyodisneyresort.portalapp.di.modules.C1792q7;
import jp.tokyodisneyresort.portalapp.di.modules.C1793r0;
import jp.tokyodisneyresort.portalapp.di.modules.C1794r1;
import jp.tokyodisneyresort.portalapp.di.modules.C1795r2;
import jp.tokyodisneyresort.portalapp.di.modules.C1796r3;
import jp.tokyodisneyresort.portalapp.di.modules.C1797r4;
import jp.tokyodisneyresort.portalapp.di.modules.C1798r5;
import jp.tokyodisneyresort.portalapp.di.modules.C1799r6;
import jp.tokyodisneyresort.portalapp.di.modules.C1800r7;
import jp.tokyodisneyresort.portalapp.di.modules.C1801s;
import jp.tokyodisneyresort.portalapp.di.modules.C1802s0;
import jp.tokyodisneyresort.portalapp.di.modules.C1803s1;
import jp.tokyodisneyresort.portalapp.di.modules.C1804s2;
import jp.tokyodisneyresort.portalapp.di.modules.C1806s4;
import jp.tokyodisneyresort.portalapp.di.modules.C1807s5;
import jp.tokyodisneyresort.portalapp.di.modules.C1808s6;
import jp.tokyodisneyresort.portalapp.di.modules.C1809s7;
import jp.tokyodisneyresort.portalapp.di.modules.C1810t;
import jp.tokyodisneyresort.portalapp.di.modules.C1811t0;
import jp.tokyodisneyresort.portalapp.di.modules.C1812t1;
import jp.tokyodisneyresort.portalapp.di.modules.C1813t2;
import jp.tokyodisneyresort.portalapp.di.modules.C1814t3;
import jp.tokyodisneyresort.portalapp.di.modules.C1815t4;
import jp.tokyodisneyresort.portalapp.di.modules.C1816t5;
import jp.tokyodisneyresort.portalapp.di.modules.C1817t6;
import jp.tokyodisneyresort.portalapp.di.modules.C1818t7;
import jp.tokyodisneyresort.portalapp.di.modules.C1819u;
import jp.tokyodisneyresort.portalapp.di.modules.C1820u0;
import jp.tokyodisneyresort.portalapp.di.modules.C1821u1;
import jp.tokyodisneyresort.portalapp.di.modules.C1822u2;
import jp.tokyodisneyresort.portalapp.di.modules.C1823u3;
import jp.tokyodisneyresort.portalapp.di.modules.C1824u4;
import jp.tokyodisneyresort.portalapp.di.modules.C1825u5;
import jp.tokyodisneyresort.portalapp.di.modules.C1826u6;
import jp.tokyodisneyresort.portalapp.di.modules.C1827u7;
import jp.tokyodisneyresort.portalapp.di.modules.C1828v;
import jp.tokyodisneyresort.portalapp.di.modules.C1829v0;
import jp.tokyodisneyresort.portalapp.di.modules.C1831v2;
import jp.tokyodisneyresort.portalapp.di.modules.C1832v3;
import jp.tokyodisneyresort.portalapp.di.modules.C1833v4;
import jp.tokyodisneyresort.portalapp.di.modules.C1834v5;
import jp.tokyodisneyresort.portalapp.di.modules.C1836v7;
import jp.tokyodisneyresort.portalapp.di.modules.C1837w;
import jp.tokyodisneyresort.portalapp.di.modules.C1838w0;
import jp.tokyodisneyresort.portalapp.di.modules.C1840w2;
import jp.tokyodisneyresort.portalapp.di.modules.C1841w3;
import jp.tokyodisneyresort.portalapp.di.modules.C1842w4;
import jp.tokyodisneyresort.portalapp.di.modules.C1843w5;
import jp.tokyodisneyresort.portalapp.di.modules.C1845w7;
import jp.tokyodisneyresort.portalapp.di.modules.C1846x;
import jp.tokyodisneyresort.portalapp.di.modules.C1847x0;
import jp.tokyodisneyresort.portalapp.di.modules.C1849x2;
import jp.tokyodisneyresort.portalapp.di.modules.C1850x3;
import jp.tokyodisneyresort.portalapp.di.modules.C1851x4;
import jp.tokyodisneyresort.portalapp.di.modules.C1852x5;
import jp.tokyodisneyresort.portalapp.di.modules.C1854x7;
import jp.tokyodisneyresort.portalapp.di.modules.C1855y;
import jp.tokyodisneyresort.portalapp.di.modules.C1856y0;
import jp.tokyodisneyresort.portalapp.di.modules.C1857y1;
import jp.tokyodisneyresort.portalapp.di.modules.C1858y2;
import jp.tokyodisneyresort.portalapp.di.modules.C1859y3;
import jp.tokyodisneyresort.portalapp.di.modules.C1860y4;
import jp.tokyodisneyresort.portalapp.di.modules.C1861y5;
import jp.tokyodisneyresort.portalapp.di.modules.C1863y7;
import jp.tokyodisneyresort.portalapp.di.modules.C1864z;
import jp.tokyodisneyresort.portalapp.di.modules.C1865z0;
import jp.tokyodisneyresort.portalapp.di.modules.C1866z1;
import jp.tokyodisneyresort.portalapp.di.modules.C1867z2;
import jp.tokyodisneyresort.portalapp.di.modules.C1868z3;
import jp.tokyodisneyresort.portalapp.di.modules.C1869z4;
import jp.tokyodisneyresort.portalapp.di.modules.C1870z5;
import jp.tokyodisneyresort.portalapp.di.modules.C4;
import jp.tokyodisneyresort.portalapp.di.modules.C5;
import jp.tokyodisneyresort.portalapp.di.modules.C6;
import jp.tokyodisneyresort.portalapp.di.modules.C7;
import jp.tokyodisneyresort.portalapp.di.modules.D4;
import jp.tokyodisneyresort.portalapp.di.modules.D5;
import jp.tokyodisneyresort.portalapp.di.modules.D6;
import jp.tokyodisneyresort.portalapp.di.modules.D7;
import jp.tokyodisneyresort.portalapp.di.modules.E4;
import jp.tokyodisneyresort.portalapp.di.modules.E5;
import jp.tokyodisneyresort.portalapp.di.modules.E6;
import jp.tokyodisneyresort.portalapp.di.modules.E7;
import jp.tokyodisneyresort.portalapp.di.modules.F4;
import jp.tokyodisneyresort.portalapp.di.modules.F5;
import jp.tokyodisneyresort.portalapp.di.modules.F6;
import jp.tokyodisneyresort.portalapp.di.modules.F7;
import jp.tokyodisneyresort.portalapp.di.modules.G4;
import jp.tokyodisneyresort.portalapp.di.modules.G5;
import jp.tokyodisneyresort.portalapp.di.modules.G6;
import jp.tokyodisneyresort.portalapp.di.modules.G7;
import jp.tokyodisneyresort.portalapp.di.modules.H4;
import jp.tokyodisneyresort.portalapp.di.modules.H5;
import jp.tokyodisneyresort.portalapp.di.modules.H6;
import jp.tokyodisneyresort.portalapp.di.modules.H7;
import jp.tokyodisneyresort.portalapp.di.modules.I4;
import jp.tokyodisneyresort.portalapp.di.modules.I5;
import jp.tokyodisneyresort.portalapp.di.modules.I6;
import jp.tokyodisneyresort.portalapp.di.modules.I7;
import jp.tokyodisneyresort.portalapp.di.modules.InterfaceC1648a7;
import jp.tokyodisneyresort.portalapp.di.modules.InterfaceC1656b6;
import jp.tokyodisneyresort.portalapp.di.modules.InterfaceC1657b7;
import jp.tokyodisneyresort.portalapp.di.modules.InterfaceC1665c6;
import jp.tokyodisneyresort.portalapp.di.modules.InterfaceC1666c7;
import jp.tokyodisneyresort.portalapp.di.modules.InterfaceC1674d6;
import jp.tokyodisneyresort.portalapp.di.modules.InterfaceC1675d7;
import jp.tokyodisneyresort.portalapp.di.modules.InterfaceC1681e4;
import jp.tokyodisneyresort.portalapp.di.modules.InterfaceC1682e5;
import jp.tokyodisneyresort.portalapp.di.modules.InterfaceC1683e6;
import jp.tokyodisneyresort.portalapp.di.modules.InterfaceC1684e7;
import jp.tokyodisneyresort.portalapp.di.modules.InterfaceC1690f4;
import jp.tokyodisneyresort.portalapp.di.modules.InterfaceC1691f5;
import jp.tokyodisneyresort.portalapp.di.modules.InterfaceC1692f6;
import jp.tokyodisneyresort.portalapp.di.modules.InterfaceC1693f7;
import jp.tokyodisneyresort.portalapp.di.modules.InterfaceC1699g4;
import jp.tokyodisneyresort.portalapp.di.modules.InterfaceC1700g5;
import jp.tokyodisneyresort.portalapp.di.modules.InterfaceC1701g6;
import jp.tokyodisneyresort.portalapp.di.modules.InterfaceC1702g7;
import jp.tokyodisneyresort.portalapp.di.modules.InterfaceC1708h4;
import jp.tokyodisneyresort.portalapp.di.modules.InterfaceC1709h5;
import jp.tokyodisneyresort.portalapp.di.modules.InterfaceC1710h6;
import jp.tokyodisneyresort.portalapp.di.modules.InterfaceC1711h7;
import jp.tokyodisneyresort.portalapp.di.modules.InterfaceC1717i4;
import jp.tokyodisneyresort.portalapp.di.modules.InterfaceC1718i5;
import jp.tokyodisneyresort.portalapp.di.modules.InterfaceC1720i7;
import jp.tokyodisneyresort.portalapp.di.modules.InterfaceC1723j1;
import jp.tokyodisneyresort.portalapp.di.modules.InterfaceC1725j3;
import jp.tokyodisneyresort.portalapp.di.modules.InterfaceC1726j4;
import jp.tokyodisneyresort.portalapp.di.modules.InterfaceC1727j5;
import jp.tokyodisneyresort.portalapp.di.modules.InterfaceC1729j7;
import jp.tokyodisneyresort.portalapp.di.modules.InterfaceC1732k1;
import jp.tokyodisneyresort.portalapp.di.modules.InterfaceC1735k4;
import jp.tokyodisneyresort.portalapp.di.modules.InterfaceC1736k5;
import jp.tokyodisneyresort.portalapp.di.modules.InterfaceC1738k7;
import jp.tokyodisneyresort.portalapp.di.modules.InterfaceC1741l1;
import jp.tokyodisneyresort.portalapp.di.modules.InterfaceC1744l4;
import jp.tokyodisneyresort.portalapp.di.modules.InterfaceC1745l5;
import jp.tokyodisneyresort.portalapp.di.modules.InterfaceC1747l7;
import jp.tokyodisneyresort.portalapp.di.modules.InterfaceC1750m1;
import jp.tokyodisneyresort.portalapp.di.modules.InterfaceC1753m4;
import jp.tokyodisneyresort.portalapp.di.modules.InterfaceC1754m5;
import jp.tokyodisneyresort.portalapp.di.modules.InterfaceC1756m7;
import jp.tokyodisneyresort.portalapp.di.modules.InterfaceC1759n1;
import jp.tokyodisneyresort.portalapp.di.modules.InterfaceC1760n2;
import jp.tokyodisneyresort.portalapp.di.modules.InterfaceC1762n4;
import jp.tokyodisneyresort.portalapp.di.modules.InterfaceC1763n5;
import jp.tokyodisneyresort.portalapp.di.modules.InterfaceC1765n7;
import jp.tokyodisneyresort.portalapp.di.modules.InterfaceC1768o1;
import jp.tokyodisneyresort.portalapp.di.modules.InterfaceC1772o5;
import jp.tokyodisneyresort.portalapp.di.modules.InterfaceC1777p1;
import jp.tokyodisneyresort.portalapp.di.modules.InterfaceC1781p5;
import jp.tokyodisneyresort.portalapp.di.modules.InterfaceC1786q1;
import jp.tokyodisneyresort.portalapp.di.modules.InterfaceC1830v1;
import jp.tokyodisneyresort.portalapp.di.modules.InterfaceC1835v6;
import jp.tokyodisneyresort.portalapp.di.modules.InterfaceC1839w1;
import jp.tokyodisneyresort.portalapp.di.modules.InterfaceC1844w6;
import jp.tokyodisneyresort.portalapp.di.modules.InterfaceC1848x1;
import jp.tokyodisneyresort.portalapp.di.modules.InterfaceC1853x6;
import jp.tokyodisneyresort.portalapp.di.modules.InterfaceC1862y6;
import jp.tokyodisneyresort.portalapp.di.modules.InterfaceC1871z6;
import jp.tokyodisneyresort.portalapp.di.modules.J4;
import jp.tokyodisneyresort.portalapp.di.modules.J5;
import jp.tokyodisneyresort.portalapp.di.modules.J6;
import jp.tokyodisneyresort.portalapp.di.modules.J7;
import jp.tokyodisneyresort.portalapp.di.modules.K4;
import jp.tokyodisneyresort.portalapp.di.modules.K5;
import jp.tokyodisneyresort.portalapp.di.modules.K6;
import jp.tokyodisneyresort.portalapp.di.modules.K7;
import jp.tokyodisneyresort.portalapp.di.modules.L4;
import jp.tokyodisneyresort.portalapp.di.modules.L5;
import jp.tokyodisneyresort.portalapp.di.modules.L6;
import jp.tokyodisneyresort.portalapp.di.modules.L7;
import jp.tokyodisneyresort.portalapp.di.modules.M4;
import jp.tokyodisneyresort.portalapp.di.modules.M5;
import jp.tokyodisneyresort.portalapp.di.modules.M6;
import jp.tokyodisneyresort.portalapp.di.modules.M7;
import jp.tokyodisneyresort.portalapp.di.modules.N4;
import jp.tokyodisneyresort.portalapp.di.modules.N5;
import jp.tokyodisneyresort.portalapp.di.modules.N6;
import jp.tokyodisneyresort.portalapp.di.modules.N7;
import jp.tokyodisneyresort.portalapp.di.modules.O4;
import jp.tokyodisneyresort.portalapp.di.modules.O5;
import jp.tokyodisneyresort.portalapp.di.modules.O6;
import jp.tokyodisneyresort.portalapp.di.modules.O7;
import jp.tokyodisneyresort.portalapp.di.modules.P4;
import jp.tokyodisneyresort.portalapp.di.modules.P5;
import jp.tokyodisneyresort.portalapp.di.modules.P6;
import jp.tokyodisneyresort.portalapp.di.modules.P7;
import jp.tokyodisneyresort.portalapp.di.modules.Q3;
import jp.tokyodisneyresort.portalapp.di.modules.Q4;
import jp.tokyodisneyresort.portalapp.di.modules.Q5;
import jp.tokyodisneyresort.portalapp.di.modules.Q6;
import jp.tokyodisneyresort.portalapp.di.modules.Q7;
import jp.tokyodisneyresort.portalapp.di.modules.R3;
import jp.tokyodisneyresort.portalapp.di.modules.R4;
import jp.tokyodisneyresort.portalapp.di.modules.R5;
import jp.tokyodisneyresort.portalapp.di.modules.R6;
import jp.tokyodisneyresort.portalapp.di.modules.R7;
import jp.tokyodisneyresort.portalapp.di.modules.S3;
import jp.tokyodisneyresort.portalapp.di.modules.S4;
import jp.tokyodisneyresort.portalapp.di.modules.S5;
import jp.tokyodisneyresort.portalapp.di.modules.S6;
import jp.tokyodisneyresort.portalapp.di.modules.S7;
import jp.tokyodisneyresort.portalapp.di.modules.T3;
import jp.tokyodisneyresort.portalapp.di.modules.T4;
import jp.tokyodisneyresort.portalapp.di.modules.T5;
import jp.tokyodisneyresort.portalapp.di.modules.T6;
import jp.tokyodisneyresort.portalapp.di.modules.T7;
import jp.tokyodisneyresort.portalapp.di.modules.U3;
import jp.tokyodisneyresort.portalapp.di.modules.U4;
import jp.tokyodisneyresort.portalapp.di.modules.U5;
import jp.tokyodisneyresort.portalapp.di.modules.U6;
import jp.tokyodisneyresort.portalapp.di.modules.U7;
import jp.tokyodisneyresort.portalapp.di.modules.V3;
import jp.tokyodisneyresort.portalapp.di.modules.V4;
import jp.tokyodisneyresort.portalapp.di.modules.V5;
import jp.tokyodisneyresort.portalapp.di.modules.V6;
import jp.tokyodisneyresort.portalapp.di.modules.V7;
import jp.tokyodisneyresort.portalapp.di.modules.W3;
import jp.tokyodisneyresort.portalapp.di.modules.W4;
import jp.tokyodisneyresort.portalapp.di.modules.W5;
import jp.tokyodisneyresort.portalapp.di.modules.W6;
import jp.tokyodisneyresort.portalapp.di.modules.W7;
import jp.tokyodisneyresort.portalapp.di.modules.X3;
import jp.tokyodisneyresort.portalapp.di.modules.X4;
import jp.tokyodisneyresort.portalapp.di.modules.X5;
import jp.tokyodisneyresort.portalapp.di.modules.X6;
import jp.tokyodisneyresort.portalapp.di.modules.X7;
import jp.tokyodisneyresort.portalapp.di.modules.Y3;
import jp.tokyodisneyresort.portalapp.di.modules.Y4;
import jp.tokyodisneyresort.portalapp.di.modules.Y5;
import jp.tokyodisneyresort.portalapp.di.modules.Y6;
import jp.tokyodisneyresort.portalapp.di.modules.Y7;
import jp.tokyodisneyresort.portalapp.di.modules.Z3;
import jp.tokyodisneyresort.portalapp.di.modules.Z4;
import jp.tokyodisneyresort.portalapp.di.modules.Z5;
import jp.tokyodisneyresort.portalapp.di.modules.Z6;
import jp.tokyodisneyresort.portalapp.di.modules.z7;
import jp.tokyodisneyresort.portalapp.domain.apis.AppVersionService;
import jp.tokyodisneyresort.portalapp.domain.apis.ApplicationService;
import jp.tokyodisneyresort.portalapp.domain.apis.AuthorizationCtokenPremierAccessService;
import jp.tokyodisneyresort.portalapp.domain.apis.AuthorizationExperienceShareService;
import jp.tokyodisneyresort.portalapp.domain.apis.AuthorizationLoginService;
import jp.tokyodisneyresort.portalapp.domain.apis.AuthorizationOnlineCheckInService;
import jp.tokyodisneyresort.portalapp.domain.apis.AuthorizationTicketService;
import jp.tokyodisneyresort.portalapp.domain.apis.AvatarService;
import jp.tokyodisneyresort.portalapp.domain.apis.ClientAnalyticsService;
import jp.tokyodisneyresort.portalapp.domain.apis.CtokenAvatarService;
import jp.tokyodisneyresort.portalapp.domain.apis.CtokenEntryRequestFacilitiesService;
import jp.tokyodisneyresort.portalapp.domain.apis.CtokenFastPassService;
import jp.tokyodisneyresort.portalapp.domain.apis.CtokenIfNeedTicketService;
import jp.tokyodisneyresort.portalapp.domain.apis.CtokenMobileOrderService;
import jp.tokyodisneyresort.portalapp.domain.apis.CtokenOnlinePhotoService;
import jp.tokyodisneyresort.portalapp.domain.apis.CtokenPremierAccessService;
import jp.tokyodisneyresort.portalapp.domain.apis.CtokenPriorityPassService;
import jp.tokyodisneyresort.portalapp.domain.apis.CtokenShowEntryPrepareService;
import jp.tokyodisneyresort.portalapp.domain.apis.CtokenShowEntryRequestService;
import jp.tokyodisneyresort.portalapp.domain.apis.CtokenShowEntryUnprepareService;
import jp.tokyodisneyresort.portalapp.domain.apis.CtokenStandbyPassAttractionService;
import jp.tokyodisneyresort.portalapp.domain.apis.CtokenStandbyPassService;
import jp.tokyodisneyresort.portalapp.domain.apis.CtokenTicketService;
import jp.tokyodisneyresort.portalapp.domain.apis.DeviceRegisterService;
import jp.tokyodisneyresort.portalapp.domain.apis.DeviceTokenService;
import jp.tokyodisneyresort.portalapp.domain.apis.ETagFacilityService;
import jp.tokyodisneyresort.portalapp.domain.apis.ETagOnlineCheckInService;
import jp.tokyodisneyresort.portalapp.domain.apis.EtagOnlinePhotoService;
import jp.tokyodisneyresort.portalapp.domain.apis.ExperienceShareService;
import jp.tokyodisneyresort.portalapp.domain.apis.FacilitiesService;
import jp.tokyodisneyresort.portalapp.domain.apis.FacilityService;
import jp.tokyodisneyresort.portalapp.domain.apis.FutureMultiAssignService;
import jp.tokyodisneyresort.portalapp.domain.apis.GuestsService;
import jp.tokyodisneyresort.portalapp.domain.apis.LastModifiedOnlineCheckInService;
import jp.tokyodisneyresort.portalapp.domain.apis.LoginService;
import jp.tokyodisneyresort.portalapp.domain.apis.MapImageService;
import jp.tokyodisneyresort.portalapp.domain.apis.NewsService;
import jp.tokyodisneyresort.portalapp.domain.apis.OnlineCheckInService;
import jp.tokyodisneyresort.portalapp.domain.apis.OnlinePhotoService;
import jp.tokyodisneyresort.portalapp.domain.apis.ParkInfoService;
import jp.tokyodisneyresort.portalapp.domain.apis.PaymentService;
import jp.tokyodisneyresort.portalapp.domain.apis.RadioNodeService;
import jp.tokyodisneyresort.portalapp.domain.apis.ReservationService;
import jp.tokyodisneyresort.portalapp.domain.apis.SimpleService;
import jp.tokyodisneyresort.portalapp.domain.apis.StandbyPassAttractionService;
import jp.tokyodisneyresort.portalapp.domain.apis.TicketService;
import jp.tokyodisneyresort.portalapp.domain.apis.TpsTokenService;
import jp.tokyodisneyresort.portalapp.domain.apis.UrlService;
import jp.tokyodisneyresort.portalapp.domain.apis.UserService;
import jp.tokyodisneyresort.portalapp.domain.apis.VeriTransService;
import jp.tokyodisneyresort.portalapp.domain.apis.VideoDownloadService;
import jp.tokyodisneyresort.portalapp.domain.onlinephoto.OnlinePhotoLogic;
import jp.tokyodisneyresort.portalapp.domain.recommendfoods.RecommendFoodsService;
import jp.tokyodisneyresort.portalapp.domain.recommendgoods.RecommendGoodsService;
import jp.tokyodisneyresort.portalapp.domain.spotlight.SpotlightService;
import jp.tokyodisneyresort.portalapp.flux.stores.AvatarSelectScreenStore;
import jp.tokyodisneyresort.portalapp.flux.stores.BaseFastPassStoreWrapper;
import jp.tokyodisneyresort.portalapp.flux.stores.BaseScreenStore;
import jp.tokyodisneyresort.portalapp.flux.stores.BuyTabScreenStore;
import jp.tokyodisneyresort.portalapp.flux.stores.CreditInfoScreenStoreWrapper;
import jp.tokyodisneyresort.portalapp.flux.stores.DebugSettingsScreenStore;
import jp.tokyodisneyresort.portalapp.flux.stores.DetailMapScreenStore;
import jp.tokyodisneyresort.portalapp.flux.stores.DetailScreenStoreWrapper;
import jp.tokyodisneyresort.portalapp.flux.stores.EatTabScreenStore;
import jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestConfirmScreenStore;
import jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestInfoScreenStore;
import jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestPreConfirmScreenStore;
import jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestScreenStore;
import jp.tokyodisneyresort.portalapp.flux.stores.ExperienceShareScreenStore;
import jp.tokyodisneyresort.portalapp.flux.stores.FacilityDetailCommonScreenStore;
import jp.tokyodisneyresort.portalapp.flux.stores.FacilityDetailScreenStore;
import jp.tokyodisneyresort.portalapp.flux.stores.FacilitySelectScreenStore;
import jp.tokyodisneyresort.portalapp.flux.stores.FastPassCancelScreenStoreWrapper;
import jp.tokyodisneyresort.portalapp.flux.stores.FastPassDetailScreenStoreWrapper;
import jp.tokyodisneyresort.portalapp.flux.stores.FastPassInfoScreenStoreWrapper;
import jp.tokyodisneyresort.portalapp.flux.stores.FastPassNonStandardDetailScreenStoreWrapper;
import jp.tokyodisneyresort.portalapp.flux.stores.FilterStoreWrapper;
import jp.tokyodisneyresort.portalapp.flux.stores.FunderfulQRScanScreenStore;
import jp.tokyodisneyresort.portalapp.flux.stores.FutureMultiAssignScreenStore;
import jp.tokyodisneyresort.portalapp.flux.stores.GoodsBarcodeScanScreenStore;
import jp.tokyodisneyresort.portalapp.flux.stores.JoinGroupIdStore;
import jp.tokyodisneyresort.portalapp.flux.stores.ListModeStoreWrapper;
import jp.tokyodisneyresort.portalapp.flux.stores.LoadingScreenStoreWrapper;
import jp.tokyodisneyresort.portalapp.flux.stores.LocationStoreWrapper;
import jp.tokyodisneyresort.portalapp.flux.stores.LoginScreenStore;
import jp.tokyodisneyresort.portalapp.flux.stores.MainMapStoreWrapper;
import jp.tokyodisneyresort.portalapp.flux.stores.MainScreenStore;
import jp.tokyodisneyresort.portalapp.flux.stores.MessageDetailScreenStore;
import jp.tokyodisneyresort.portalapp.flux.stores.MessageListScreenStore;
import jp.tokyodisneyresort.portalapp.flux.stores.MobileOrderConflictScreenStore;
import jp.tokyodisneyresort.portalapp.flux.stores.MobileOrderScreenStore;
import jp.tokyodisneyresort.portalapp.flux.stores.MobileOrderTicketSelectScreenStore;
import jp.tokyodisneyresort.portalapp.flux.stores.MyTabContentStoreWrapper;
import jp.tokyodisneyresort.portalapp.flux.stores.NewsDetailScreenStore;
import jp.tokyodisneyresort.portalapp.flux.stores.NewsListScreenStore;
import jp.tokyodisneyresort.portalapp.flux.stores.NewsStoreWrapper;
import jp.tokyodisneyresort.portalapp.flux.stores.NicknameChangeScreenStore;
import jp.tokyodisneyresort.portalapp.flux.stores.NotificationSettingsStore;
import jp.tokyodisneyresort.portalapp.flux.stores.OnlineCheckInScreenStore;
import jp.tokyodisneyresort.portalapp.flux.stores.OtherTabContentStoreWrapper;
import jp.tokyodisneyresort.portalapp.flux.stores.OthersTabScreenStore;
import jp.tokyodisneyresort.portalapp.flux.stores.ParkInfoScreenStore;
import jp.tokyodisneyresort.portalapp.flux.stores.PhotoKeyScreenStore;
import jp.tokyodisneyresort.portalapp.flux.stores.PhotoMapScreenStore;
import jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore;
import jp.tokyodisneyresort.portalapp.flux.stores.PlayTabScreenStore;
import jp.tokyodisneyresort.portalapp.flux.stores.PortalFirebaseMessagingStoreWrapper;
import jp.tokyodisneyresort.portalapp.flux.stores.PremierAccessScreenStore;
import jp.tokyodisneyresort.portalapp.flux.stores.PriorityPassScreenStore;
import jp.tokyodisneyresort.portalapp.flux.stores.PurchaseHistoryStore;
import jp.tokyodisneyresort.portalapp.flux.stores.PushLoadingScreenStore;
import jp.tokyodisneyresort.portalapp.flux.stores.RecommendFoodsDetailScreenStore;
import jp.tokyodisneyresort.portalapp.flux.stores.RefactoredFastPassScreenStore;
import jp.tokyodisneyresort.portalapp.flux.stores.ReservationStoreWrapper;
import jp.tokyodisneyresort.portalapp.flux.stores.SpotLightDetailScreenStore;
import jp.tokyodisneyresort.portalapp.flux.stores.TicketDetailScreenStore;
import jp.tokyodisneyresort.portalapp.flux.stores.TicketQRScanScreenStore;
import jp.tokyodisneyresort.portalapp.flux.stores.TpsTicketSelectScreenStore;
import jp.tokyodisneyresort.portalapp.flux.stores.TpsWebViewScreenStore;
import jp.tokyodisneyresort.portalapp.flux.stores.Tvc2WebViewScreenStore;
import jp.tokyodisneyresort.portalapp.flux.stores.UseDateSelectScreenStore;
import jp.tokyodisneyresort.portalapp.flux.stores.UserSettingsScreenStore;
import jp.tokyodisneyresort.portalapp.flux.stores.UserStoreWrapper;
import jp.tokyodisneyresort.portalapp.flux.stores.WinningEntryRequestDetailStoreWrapper;
import jp.tokyodisneyresort.portalapp.flux.stores.ticketselect.TicketSelectScreenStore;
import jp.tokyodisneyresort.portalapp.flux.stores.timeselect.ContentTimeSelectScreenShareStore;
import jp.tokyodisneyresort.portalapp.flux.stores.timeselect.ContentTimeSelectScreenStore;
import jp.tokyodisneyresort.portalapp.ui.avatar.AvatarSelectActivity;
import jp.tokyodisneyresort.portalapp.ui.creditcard.CreditInfoActivity;
import jp.tokyodisneyresort.portalapp.ui.details.DetailActivity;
import jp.tokyodisneyresort.portalapp.ui.details.facility.AttractionDetailFragment;
import jp.tokyodisneyresort.portalapp.ui.details.facility.EntertainmentDetailFragment;
import jp.tokyodisneyresort.portalapp.ui.details.facility.FacilityDetailActivity;
import jp.tokyodisneyresort.portalapp.ui.details.facility.GreetingDetailFragment;
import jp.tokyodisneyresort.portalapp.ui.details.facility.RestaurantDetailFragment;
import jp.tokyodisneyresort.portalapp.ui.details.facility.ServiceDetailFragment;
import jp.tokyodisneyresort.portalapp.ui.details.facility.ShopDetailFragment;
import jp.tokyodisneyresort.portalapp.ui.details.facility.SnapPhotoDetailFragment;
import jp.tokyodisneyresort.portalapp.ui.details.k0;
import jp.tokyodisneyresort.portalapp.ui.details.map.DetailMapActivity;
import jp.tokyodisneyresort.portalapp.ui.details.v;
import jp.tokyodisneyresort.portalapp.ui.entryrequest.EntryRequestActivity;
import jp.tokyodisneyresort.portalapp.ui.entryrequest.EntryRequestConfirmFragment;
import jp.tokyodisneyresort.portalapp.ui.entryrequest.EntryRequestConflictFragment;
import jp.tokyodisneyresort.portalapp.ui.entryrequest.EntryRequestDetailFragment;
import jp.tokyodisneyresort.portalapp.ui.entryrequest.EntryRequestInfoActivity;
import jp.tokyodisneyresort.portalapp.ui.entryrequest.EntryRequestPreConfirmFragment;
import jp.tokyodisneyresort.portalapp.ui.entryrequest.EntryRequestSelectFragment;
import jp.tokyodisneyresort.portalapp.ui.entryrequest.EntryRequestTicketConfirmFragment;
import jp.tokyodisneyresort.portalapp.ui.entryrequest.EntryRequestTicketSelectFragment;
import jp.tokyodisneyresort.portalapp.ui.entryrequest.EntryRequestTimeSelectFragment;
import jp.tokyodisneyresort.portalapp.ui.experienceshare.ExperienceShareActivity;
import jp.tokyodisneyresort.portalapp.ui.experienceshare.group.ExperienceShareGroupMemberListFragment;
import jp.tokyodisneyresort.portalapp.ui.experienceshare.roomkey.ExperienceShareRoomKeyUserListFragment;
import jp.tokyodisneyresort.portalapp.ui.experienceshare.roomkey.ExperienceShareRoomKeyUserSelectFragment;
import jp.tokyodisneyresort.portalapp.ui.fastpass.FastPassCancelActivity;
import jp.tokyodisneyresort.portalapp.ui.fastpass.FastPassDetailActivity;
import jp.tokyodisneyresort.portalapp.ui.fastpass.FastPassNonStandardDetailActivity;
import jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.RefactoredFastPassActivity;
import jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.RefactoredFastPassConfirmFragment;
import jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.RefactoredFastPassConflictFragment;
import jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.RefactoredFastPassTicketSelectFragment;
import jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.StandbyPassFacilityDetailFragment;
import jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.StandbyPassFacilitySelectFragment;
import jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.StandbyPassTicketConfirmFragment;
import jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.StandbyPassTimeSelectFragment;
import jp.tokyodisneyresort.portalapp.ui.fastpassinfo.FastPassInfoActivity;
import jp.tokyodisneyresort.portalapp.ui.fcm.PortalFirebaseMessagingService;
import jp.tokyodisneyresort.portalapp.ui.fcm.PushLoadingActivity;
import jp.tokyodisneyresort.portalapp.ui.filter.FilterActivity;
import jp.tokyodisneyresort.portalapp.ui.funderful.FunderfulQRScanActivity;
import jp.tokyodisneyresort.portalapp.ui.futuremulti.FutureMultiAssignActivity;
import jp.tokyodisneyresort.portalapp.ui.login.LoginActivity;
import jp.tokyodisneyresort.portalapp.ui.login.LoginOneIDActivity;
import jp.tokyodisneyresort.portalapp.ui.main.MainActivity;
import jp.tokyodisneyresort.portalapp.ui.main.buy.GoodsBarcodeScanActivity;
import jp.tokyodisneyresort.portalapp.ui.main.list.ListModeView;
import jp.tokyodisneyresort.portalapp.ui.main.my.MyTabContentView;
import jp.tokyodisneyresort.portalapp.ui.main.my.SpotLightDetailActivity;
import jp.tokyodisneyresort.portalapp.ui.main.my.l4;
import jp.tokyodisneyresort.portalapp.ui.mobileorder.MobileOrderConflictActivity;
import jp.tokyodisneyresort.portalapp.ui.mobileorder.MobileOrderTicketSelectActivity;
import jp.tokyodisneyresort.portalapp.ui.mobileorder.MobileOrderWebViewActivity;
import jp.tokyodisneyresort.portalapp.ui.news.BrazeRoutingActivity;
import jp.tokyodisneyresort.portalapp.ui.news.MessageDetailActivity;
import jp.tokyodisneyresort.portalapp.ui.news.MessageListActivity;
import jp.tokyodisneyresort.portalapp.ui.news.NewsDetailActivity;
import jp.tokyodisneyresort.portalapp.ui.news.NewsListActivity;
import jp.tokyodisneyresort.portalapp.ui.nicknamechange.NicknameChangeActivity;
import jp.tokyodisneyresort.portalapp.ui.onlinecheckin.OnlineCheckInActivity;
import jp.tokyodisneyresort.portalapp.ui.onlinecheckin.assign.AssignFragment;
import jp.tokyodisneyresort.portalapp.ui.onlinecheckin.attend.MinimumAttendFragment;
import jp.tokyodisneyresort.portalapp.ui.onlinecheckin.attention.AttentionFragment;
import jp.tokyodisneyresort.portalapp.ui.onlinecheckin.checkin.CheckInFragment;
import jp.tokyodisneyresort.portalapp.ui.onlinecheckin.guide.OnlineCheckInGuideFragment;
import jp.tokyodisneyresort.portalapp.ui.onlinecheckin.information.OnlineCheckInInformationFragment;
import jp.tokyodisneyresort.portalapp.ui.onlinecheckin.key.SmartKeyFragment;
import jp.tokyodisneyresort.portalapp.ui.onlinecheckin.notice.OnlineCheckInNoticeFragment;
import jp.tokyodisneyresort.portalapp.ui.onlinecheckin.unlocktutorial.UnLockTutorialFragment;
import jp.tokyodisneyresort.portalapp.ui.onlinecheckin.use.HowToUseOnlineCheckInFragment;
import jp.tokyodisneyresort.portalapp.ui.otherInformation.DebugSettingsActivity;
import jp.tokyodisneyresort.portalapp.ui.parkInformation.ParkInformationActivity;
import jp.tokyodisneyresort.portalapp.ui.photo.PhotoActivity;
import jp.tokyodisneyresort.portalapp.ui.photo.authorize.AuthorizeWebViewFragment;
import jp.tokyodisneyresort.portalapp.ui.photo.cdlabel.CdLabelFragment;
import jp.tokyodisneyresort.portalapp.ui.photo.list.OrderCompleteFragment;
import jp.tokyodisneyresort.portalapp.ui.photo.list.OrderDetailFragment;
import jp.tokyodisneyresort.portalapp.ui.photo.list.PaymentMethodsChangeFragment;
import jp.tokyodisneyresort.portalapp.ui.photo.list.PhotoListFragment;
import jp.tokyodisneyresort.portalapp.ui.photo.orderconfirmation.OrderConfirmationFragment;
import jp.tokyodisneyresort.portalapp.ui.photo.orderfixing.OrderFixingFragment;
import jp.tokyodisneyresort.portalapp.ui.photo.purchase.ConvenienceStoreFragment;
import jp.tokyodisneyresort.portalapp.ui.photo.purchase.DeliveryDestinationFragment;
import jp.tokyodisneyresort.portalapp.ui.photo.purchase.DeliveryTimeFragment;
import jp.tokyodisneyresort.portalapp.ui.photo.purchase.history.PhotoPurchaseHistoryListFragment;
import jp.tokyodisneyresort.portalapp.ui.photo.scan.RideShotScanFragment;
import jp.tokyodisneyresort.portalapp.ui.photokey.PhotoKeyActivity;
import jp.tokyodisneyresort.portalapp.ui.photomap.PhotoMapActivity;
import jp.tokyodisneyresort.portalapp.ui.photomap.list.PhotoMapListFragment;
import jp.tokyodisneyresort.portalapp.ui.photomap.map.PhotoMapFragment;
import jp.tokyodisneyresort.portalapp.ui.premieraccess.PremierAccessActivity;
import jp.tokyodisneyresort.portalapp.ui.premieraccess.PremierAccessAuthorizeFragment;
import jp.tokyodisneyresort.portalapp.ui.premieraccess.PremierAccessConfirmFragment;
import jp.tokyodisneyresort.portalapp.ui.premieraccess.PremierAccessConflictFragment;
import jp.tokyodisneyresort.portalapp.ui.premieraccess.PremierAccessFacilityDetailFragment;
import jp.tokyodisneyresort.portalapp.ui.premieraccess.PremierAccessFacilitySelectFragment;
import jp.tokyodisneyresort.portalapp.ui.premieraccess.PremierAccessPurchaseAgreementFragment;
import jp.tokyodisneyresort.portalapp.ui.premieraccess.PremierAccessSelectAreaFragment;
import jp.tokyodisneyresort.portalapp.ui.premieraccess.PremierAccessSelectChildSeatFragment;
import jp.tokyodisneyresort.portalapp.ui.premieraccess.PremierAccessSelectDurationFragment;
import jp.tokyodisneyresort.portalapp.ui.premieraccess.PremierAccessTicketConfirmFragment;
import jp.tokyodisneyresort.portalapp.ui.premieraccess.PremierAccessTicketSelectFragment;
import jp.tokyodisneyresort.portalapp.ui.premieraccess.PremierAccessTimeSelectFragment;
import jp.tokyodisneyresort.portalapp.ui.prioritypass.PriorityPassActivity;
import jp.tokyodisneyresort.portalapp.ui.prioritypass.PriorityPassConfirmFragment;
import jp.tokyodisneyresort.portalapp.ui.prioritypass.PriorityPassConflictFragment;
import jp.tokyodisneyresort.portalapp.ui.prioritypass.PriorityPassFacilityDetailFragment;
import jp.tokyodisneyresort.portalapp.ui.prioritypass.PriorityPassFacilitySelectFragment;
import jp.tokyodisneyresort.portalapp.ui.prioritypass.PriorityPassTicketSelectFragment;
import jp.tokyodisneyresort.portalapp.ui.purchasehistory.PurchaseHistoryActivity;
import jp.tokyodisneyresort.portalapp.ui.qr.TicketQRScanActivity;
import jp.tokyodisneyresort.portalapp.ui.recommendfoodsdetail.RecommendFoodsDetailActivity;
import jp.tokyodisneyresort.portalapp.ui.ticket.TicketDetailActivity;
import jp.tokyodisneyresort.portalapp.ui.tpsticketselect.TpsTicketSelectActivity;
import jp.tokyodisneyresort.portalapp.ui.usedateselect.UseDateSelectActivity;
import jp.tokyodisneyresort.portalapp.ui.user.JoinGroupIdActivity;
import jp.tokyodisneyresort.portalapp.ui.user.NotificationSettingsActivity;
import jp.tokyodisneyresort.portalapp.ui.user.UserSettingsActivity;
import jp.tokyodisneyresort.portalapp.ui.webview.TpsWebViewActivity;
import jp.tokyodisneyresort.portalapp.ui.webview.Tvc2WebViewActivity;
import jp.tokyodisneyresort.portalapp.ui.winningentryrequestdetail.WinningEntryRequestDetailActivity;
import n9.t0;
import na.p;
import o9.j0;
import p015f7.e;
import p015f7.f;
import p015f7.g;
import p015f7.h;
import p042o7.b;
import p063v5.AbstractC1926u;
import p081z7.a;
import p081z7.i;
import retrofit2.Retrofit;
import u9.r;
import va.a0;
import w8.d;
import w8.q;
import x8.N3;
import x8.O3;
import x8.P3;
import x8.d3;
import x8.e0;
import x8.e3;
import x8.f3;
import x8.g3;
import x8.h3;
import x8.i0;
import x8.l1;
import x8.l3;
import x8.o4;
import x8.p4;
import x8.r4;
import x8.s1;
import x8.t1;
import x8.x;
import x8.x0;
import x8.y;
import x9.h0;
import xa.k;

/* JADX INFO: compiled from: DaggerApplicationComponent.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class c {

    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class A implements B6 {
        private final C2186a a;
        private final A b;
        private h<androidx.lifecycle.I> c;
        private h<DebugSettingsActivity> d;
        private h e;
        private h<androidx.lifecycle.K.b> f;
        private h<DebugSettingsScreenStore> g;
        private h<x> h;

        private void b(jp.tokyodisneyresort.portalapp.di.modules.O0 o0, DebugSettingsActivity debugSettingsActivity) {
            this.c = p015f7.c.c(jp.tokyodisneyresort.portalapp.di.modules.R0.a(o0, this.a.V));
            this.d = e.a(debugSettingsActivity);
            f fVarB = f.b(2).c(BaseScreenStore.class, this.a.W).c(DebugSettingsScreenStore.class, this.c).b();
            this.e = fVarB;
            jp.tokyodisneyresort.portalapp.di.modules.B0 b0A = jp.tokyodisneyresort.portalapp.di.modules.B0.a(fVarB);
            this.f = b0A;
            this.g = p015f7.c.c(jp.tokyodisneyresort.portalapp.di.modules.Q0.a(o0, this.d, b0A));
            this.h = p015f7.c.c(jp.tokyodisneyresort.portalapp.di.modules.P0.a(o0));
        }

        /* JADX WARN: Multi-variable type inference failed */
        private DebugSettingsActivity d(DebugSettingsActivity debugSettingsActivity) {
            r0.m(debugSettingsActivity, f());
            r0.f(debugSettingsActivity, this.a.u1());
            r0.a(debugSettingsActivity, (d) this.a.V.get());
            r0.k(debugSettingsActivity, (NewsStoreWrapper) this.a.N0.get());
            r0.i(debugSettingsActivity, (x8.R2) this.a.Q0.get());
            r0.j(debugSettingsActivity, (q) this.a.R0.get());
            r0.d(debugSettingsActivity, (BaseFastPassStoreWrapper) this.a.S0.get());
            r0.b(debugSettingsActivity, (x8.d) this.a.e1.get());
            r0.c(debugSettingsActivity, (q) this.a.f1.get());
            r0.e(debugSettingsActivity, this.a.u1());
            r0.h(debugSettingsActivity, (LocationStoreWrapper) this.a.g1.get());
            r0.l(debugSettingsActivity, (UserStoreWrapper) this.a.h1.get());
            r0.g(debugSettingsActivity, (p069w7.U) this.a.k1.get());
            N9.h.c(debugSettingsActivity, (s1) this.a.s1.get());
            N9.h.d(debugSettingsActivity, (q) this.a.t1.get());
            N9.h.f(debugSettingsActivity, (o4) this.a.P1.get());
            N9.h.g(debugSettingsActivity, (q) this.a.Q1.get());
            N9.h.e(debugSettingsActivity, this.g.get());
            N9.h.a(debugSettingsActivity, this.h.get());
            N9.h.b(debugSettingsActivity, (d) this.a.V.get());
            return debugSettingsActivity;
        }

        private Map<Class<? extends androidx.lifecycle.I>, b<androidx.lifecycle.I>> e() {
            return AbstractC1926u.n(BaseScreenStore.class, this.a.W, DebugSettingsScreenStore.class, this.c);
        }

        private androidx.lifecycle.K.b f() {
            return jp.tokyodisneyresort.portalapp.di.modules.B0.c(e());
        }

        @Override // dagger.android.a
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void a(DebugSettingsActivity debugSettingsActivity) {
            d(debugSettingsActivity);
        }

        private A(C2186a c2186a, jp.tokyodisneyresort.portalapp.di.modules.O0 o0, DebugSettingsActivity debugSettingsActivity) {
            this.b = this;
            this.a = c2186a;
            b(o0, debugSettingsActivity);
        }
    }

    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class A0 implements jp.tokyodisneyresort.portalapp.di.modules.E1.a {
        private final C2186a a;
        private final C2276p0 b;

        @Override // dagger.android.a.InterfaceC0080a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public jp.tokyodisneyresort.portalapp.di.modules.E1 a(GreetingDetailFragment greetingDetailFragment) {
            g.b(greetingDetailFragment);
            return new B0(this.a, this.b, greetingDetailFragment);
        }

        private A0(C2186a c2186a, C2276p0 c2276p0) {
            this.a = c2186a;
            this.b = c2276p0;
        }
    }

    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class A1 implements Q4 {
        private final C2186a a;
        private final J1 b;
        private final A1 c;

        /* JADX WARN: Multi-variable type inference failed */
        private OrderDetailFragment c(OrderDetailFragment orderDetailFragment) {
            p012e7.c.a(orderDetailFragment, this.b.g());
            o.a(orderDetailFragment, (d) this.a.V.get());
            o.d(orderDetailFragment, (PhotoScreenStore) this.b.t.get());
            o.c(orderDetailFragment, (h3) this.b.u.get());
            o.b(orderDetailFragment, (p069w7.U) this.a.k1.get());
            return orderDetailFragment;
        }

        @Override // dagger.android.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(OrderDetailFragment orderDetailFragment) {
            c(orderDetailFragment);
        }

        private A1(C2186a c2186a, J1 j1, OrderDetailFragment orderDetailFragment) {
            this.c = this;
            this.a = c2186a;
            this.b = j1;
        }
    }

    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class A2 implements D5 {
        private final C2186a a;
        private final C2314y2 b;
        private final A2 c;

        /* JADX WARN: Multi-variable type inference failed */
        private PriorityPassConfirmFragment c(PriorityPassConfirmFragment priorityPassConfirmFragment) {
            p012e7.c.a(priorityPassConfirmFragment, this.b.k());
            ja.x.b(priorityPassConfirmFragment, (d) this.a.V.get());
            ja.x.d(priorityPassConfirmFragment, (PriorityPassScreenStore) this.b.l.get());
            ja.x.a(priorityPassConfirmFragment, (x8.q3) this.b.n.get());
            ja.x.c(priorityPassConfirmFragment, (p069w7.U) this.a.k1.get());
            return priorityPassConfirmFragment;
        }

        @Override // dagger.android.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(PriorityPassConfirmFragment priorityPassConfirmFragment) {
            c(priorityPassConfirmFragment);
        }

        private A2(C2186a c2186a, C2314y2 c2314y2, PriorityPassConfirmFragment priorityPassConfirmFragment) {
            this.c = this;
            this.a = c2186a;
            this.b = c2314y2;
        }
    }

    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class A3 implements InterfaceC1738k7.a {
        private final C2186a a;

        @Override // dagger.android.a.InterfaceC0080a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public InterfaceC1738k7 a(TpsWebViewActivity tpsWebViewActivity) {
            g.b(tpsWebViewActivity);
            return new B3(this.a, new F7(), tpsWebViewActivity);
        }

        private A3(C2186a c2186a) {
            this.a = c2186a;
        }
    }

    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class B implements M4.a {
        private final C2186a a;
        private final J1 b;

        @Override // dagger.android.a.InterfaceC0080a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public M4 a(DeliveryDestinationFragment deliveryDestinationFragment) {
            g.b(deliveryDestinationFragment);
            return new C(this.a, this.b, deliveryDestinationFragment);
        }

        private B(C2186a c2186a, J1 j1) {
            this.a = c2186a;
            this.b = j1;
        }
    }

    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class B0 implements jp.tokyodisneyresort.portalapp.di.modules.E1 {
        private final C2186a a;
        private final C2276p0 b;
        private final B0 c;

        private GreetingDetailFragment c(GreetingDetailFragment greetingDetailFragment) {
            p012e7.c.a(greetingDetailFragment, this.b.g());
            u.a(greetingDetailFragment, (d) this.a.V.get());
            u.c(greetingDetailFragment, (FacilityDetailCommonScreenStore) this.b.n.get());
            u.b(greetingDetailFragment, (x8.W) this.b.o.get());
            return greetingDetailFragment;
        }

        @Override // dagger.android.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(GreetingDetailFragment greetingDetailFragment) {
            c(greetingDetailFragment);
        }

        private B0(C2186a c2186a, C2276p0 c2276p0, GreetingDetailFragment greetingDetailFragment) {
            this.c = this;
            this.a = c2186a;
            this.b = c2276p0;
        }
    }

    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class B1 implements R4.a {
        private final C2186a a;
        private final J1 b;

        @Override // dagger.android.a.InterfaceC0080a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public R4 a(OrderFixingFragment orderFixingFragment) {
            g.b(orderFixingFragment);
            return new C1(this.a, this.b, orderFixingFragment);
        }

        private B1(C2186a c2186a, J1 j1) {
            this.a = c2186a;
            this.b = j1;
        }
    }

    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class B2 implements E5.a {
        private final C2186a a;
        private final C2314y2 b;

        @Override // dagger.android.a.InterfaceC0080a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public E5 a(PriorityPassConflictFragment priorityPassConflictFragment) {
            g.b(priorityPassConflictFragment);
            return new C2(this.a, this.b, priorityPassConflictFragment);
        }

        private B2(C2186a c2186a, C2314y2 c2314y2) {
            this.a = c2186a;
            this.b = c2314y2;
        }
    }

    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class B3 implements InterfaceC1738k7 {
        private final C2186a a;
        private final B3 b;
        private h<androidx.lifecycle.I> c;
        private h<TpsWebViewActivity> d;
        private h e;
        private h<androidx.lifecycle.K.b> f;
        private h<TpsWebViewScreenStore> g;
        private h<N3> h;

        private void b(F7 f9, TpsWebViewActivity tpsWebViewActivity) {
            this.c = p015f7.c.c(I7.a(f9, this.a.V));
            this.d = e.a(tpsWebViewActivity);
            f fVarB = f.b(2).c(BaseScreenStore.class, this.a.W).c(TpsWebViewScreenStore.class, this.c).b();
            this.e = fVarB;
            jp.tokyodisneyresort.portalapp.di.modules.B0 b0A = jp.tokyodisneyresort.portalapp.di.modules.B0.a(fVarB);
            this.f = b0A;
            this.g = p015f7.c.c(H7.a(f9, this.d, b0A));
            this.h = p015f7.c.c(G7.a(f9, this.a.t2));
        }

        /* JADX WARN: Multi-variable type inference failed */
        private TpsWebViewActivity d(TpsWebViewActivity tpsWebViewActivity) {
            r0.m(tpsWebViewActivity, f());
            r0.f(tpsWebViewActivity, this.a.u1());
            r0.a(tpsWebViewActivity, (d) this.a.V.get());
            r0.k(tpsWebViewActivity, (NewsStoreWrapper) this.a.N0.get());
            r0.i(tpsWebViewActivity, (x8.R2) this.a.Q0.get());
            r0.j(tpsWebViewActivity, (q) this.a.R0.get());
            r0.d(tpsWebViewActivity, (BaseFastPassStoreWrapper) this.a.S0.get());
            r0.b(tpsWebViewActivity, (x8.d) this.a.e1.get());
            r0.c(tpsWebViewActivity, (q) this.a.f1.get());
            r0.e(tpsWebViewActivity, this.a.u1());
            r0.h(tpsWebViewActivity, (LocationStoreWrapper) this.a.g1.get());
            r0.l(tpsWebViewActivity, (UserStoreWrapper) this.a.h1.get());
            r0.g(tpsWebViewActivity, (p069w7.U) this.a.k1.get());
            wa.K0.e(tpsWebViewActivity, this.g.get());
            wa.K0.a(tpsWebViewActivity, this.h.get());
            wa.K0.c(tpsWebViewActivity, (d) this.a.V.get());
            wa.K0.f(tpsWebViewActivity, (o4) this.a.P1.get());
            wa.K0.b(tpsWebViewActivity, (q) this.a.Q1.get());
            wa.K0.d(tpsWebViewActivity, (T7.f) this.a.I0.get());
            return tpsWebViewActivity;
        }

        private Map<Class<? extends androidx.lifecycle.I>, b<androidx.lifecycle.I>> e() {
            return AbstractC1926u.n(BaseScreenStore.class, this.a.W, TpsWebViewScreenStore.class, this.c);
        }

        private androidx.lifecycle.K.b f() {
            return jp.tokyodisneyresort.portalapp.di.modules.B0.c(e());
        }

        @Override // dagger.android.a
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void a(TpsWebViewActivity tpsWebViewActivity) {
            d(tpsWebViewActivity);
        }

        private B3(C2186a c2186a, F7 f9, TpsWebViewActivity tpsWebViewActivity) {
            this.b = this;
            this.a = c2186a;
            b(f9, tpsWebViewActivity);
        }
    }

    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class C implements M4 {
        private final C2186a a;
        private final J1 b;
        private final C c;

        /* JADX WARN: Multi-variable type inference failed */
        private DeliveryDestinationFragment c(DeliveryDestinationFragment deliveryDestinationFragment) {
            p012e7.c.a(deliveryDestinationFragment, this.b.g());
            aa.D.a(deliveryDestinationFragment, (d) this.a.V.get());
            aa.D.d(deliveryDestinationFragment, (PhotoScreenStore) this.b.t.get());
            aa.D.c(deliveryDestinationFragment, (h3) this.b.u.get());
            aa.D.b(deliveryDestinationFragment, (p069w7.U) this.a.k1.get());
            return deliveryDestinationFragment;
        }

        @Override // dagger.android.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(DeliveryDestinationFragment deliveryDestinationFragment) {
            c(deliveryDestinationFragment);
        }

        private C(C2186a c2186a, J1 j1, DeliveryDestinationFragment deliveryDestinationFragment) {
            this.c = this;
            this.a = c2186a;
            this.b = j1;
        }
    }

    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class C0 implements InterfaceC1708h4.a {
        private final C2186a a;
        private final C2273o1 b;

        @Override // dagger.android.a.InterfaceC0080a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public InterfaceC1708h4 a(HowToUseOnlineCheckInFragment howToUseOnlineCheckInFragment) {
            g.b(howToUseOnlineCheckInFragment);
            return new D0(this.a, this.b, howToUseOnlineCheckInFragment);
        }

        private C0(C2186a c2186a, C2273o1 c2273o1) {
            this.a = c2186a;
            this.b = c2273o1;
        }
    }

    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class C1 implements R4 {
        private final C2186a a;
        private final J1 b;
        private final C1 c;

        /* JADX WARN: Multi-variable type inference failed */
        private OrderFixingFragment c(OrderFixingFragment orderFixingFragment) {
            p012e7.c.a(orderFixingFragment, this.b.g());
            Z9.Z.a(orderFixingFragment, (d) this.a.V.get());
            Z9.Z.d(orderFixingFragment, (PhotoScreenStore) this.b.t.get());
            Z9.Z.c(orderFixingFragment, (h3) this.b.u.get());
            Z9.Z.b(orderFixingFragment, (p069w7.U) this.a.k1.get());
            return orderFixingFragment;
        }

        @Override // dagger.android.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(OrderFixingFragment orderFixingFragment) {
            c(orderFixingFragment);
        }

        private C1(C2186a c2186a, J1 j1, OrderFixingFragment orderFixingFragment) {
            this.c = this;
            this.a = c2186a;
            this.b = j1;
        }
    }

    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class C2 implements E5 {
        private final C2186a a;
        private final C2314y2 b;
        private final C2 c;

        private PriorityPassConflictFragment c(PriorityPassConflictFragment priorityPassConflictFragment) {
            p012e7.c.a(priorityPassConflictFragment, this.b.k());
            ja.D.b(priorityPassConflictFragment, (d) this.a.V.get());
            ja.D.c(priorityPassConflictFragment, (PriorityPassScreenStore) this.b.l.get());
            ja.D.a(priorityPassConflictFragment, (x8.q3) this.b.n.get());
            return priorityPassConflictFragment;
        }

        @Override // dagger.android.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(PriorityPassConflictFragment priorityPassConflictFragment) {
            c(priorityPassConflictFragment);
        }

        private C2(C2186a c2186a, C2314y2 c2314y2, PriorityPassConflictFragment priorityPassConflictFragment) {
            this.c = this;
            this.a = c2186a;
            this.b = c2314y2;
        }
    }

    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class C3 implements z7.g.a {
        private final C2186a a;
        private final O0 b;

        @Override // dagger.android.a.InterfaceC0080a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public p081z7.g a(w9.c cVar) {
            g.b(cVar);
            return new D3(this.a, this.b, cVar);
        }

        private C3(C2186a c2186a, O0 o0) {
            this.a = c2186a;
            this.b = o0;
        }
    }

    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class D implements N4.a {
        private final C2186a a;
        private final J1 b;

        @Override // dagger.android.a.InterfaceC0080a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public N4 a(DeliveryTimeFragment deliveryTimeFragment) {
            g.b(deliveryTimeFragment);
            return new E(this.a, this.b, deliveryTimeFragment);
        }

        private D(C2186a c2186a, J1 j1) {
            this.a = c2186a;
            this.b = j1;
        }
    }

    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class D0 implements InterfaceC1708h4 {
        private final C2186a a;
        private final C2273o1 b;
        private final D0 c;

        private HowToUseOnlineCheckInFragment c(HowToUseOnlineCheckInFragment howToUseOnlineCheckInFragment) {
            p012e7.c.a(howToUseOnlineCheckInFragment, this.b.f());
            return howToUseOnlineCheckInFragment;
        }

        @Override // dagger.android.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(HowToUseOnlineCheckInFragment howToUseOnlineCheckInFragment) {
            c(howToUseOnlineCheckInFragment);
        }

        private D0(C2186a c2186a, C2273o1 c2273o1, HowToUseOnlineCheckInFragment howToUseOnlineCheckInFragment) {
            this.c = this;
            this.a = c2186a;
            this.b = c2273o1;
        }
    }

    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class D1 implements m {
        private final C2186a a;
        private final D1 b;
        private h<OtherTabContentStoreWrapper> c;
        private h<d3> d;
        private h<q<D8.E>> e;

        private void b(C1789q4 c1789q4) {
            this.c = p015f7.c.c(C1815t4.a(c1789q4));
            this.d = p015f7.c.c(C1806s4.a(c1789q4, this.a.I0));
            this.e = p015f7.c.c(C1797r4.a(c1789q4, this.c));
        }

        /* JADX WARN: Multi-variable type inference failed */
        private u9.q c(u9.q qVar) {
            r.e(qVar, this.c.get());
            r.a(qVar, this.d.get());
            r.b(qVar, this.e.get());
            r.d(qVar, (LocationStoreWrapper) this.a.g1.get());
            r.f(qVar, (UserStoreWrapper) this.a.h1.get());
            r.c(qVar, (p069w7.U) this.a.k1.get());
            return qVar;
        }

        @Override // p077y7.m
        public void a(u9.q qVar) {
            c(qVar);
        }

        private D1(C2186a c2186a, C1789q4 c1789q4) {
            this.b = this;
            this.a = c2186a;
            b(c1789q4);
        }
    }

    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class D2 implements F5.a {
        private final C2186a a;
        private final C2314y2 b;

        @Override // dagger.android.a.InterfaceC0080a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public F5 a(PriorityPassFacilityDetailFragment priorityPassFacilityDetailFragment) {
            g.b(priorityPassFacilityDetailFragment);
            return new E2(this.a, this.b, priorityPassFacilityDetailFragment);
        }

        private D2(C2186a c2186a, C2314y2 c2314y2) {
            this.a = c2186a;
            this.b = c2314y2;
        }
    }

    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class D3 implements p081z7.g {
        private final C2186a a;
        private final O0 b;
        private final D3 c;

        private w9.c c(w9.c cVar) {
            p012e7.c.a(cVar, this.b.g());
            w9.d.a(cVar, (d) this.a.V.get());
            w9.d.c(cVar, (MainScreenStore) this.b.i.get());
            w9.d.b(cVar, (x8.G1) this.b.j.get());
            return cVar;
        }

        @Override // dagger.android.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(w9.c cVar) {
            c(cVar);
        }

        private D3(C2186a c2186a, O0 o0, w9.c cVar) {
            this.c = this;
            this.a = c2186a;
            this.b = o0;
        }
    }

    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class E implements N4 {
        private final C2186a a;
        private final J1 b;
        private final E c;

        /* JADX WARN: Multi-variable type inference failed */
        private DeliveryTimeFragment c(DeliveryTimeFragment deliveryTimeFragment) {
            p012e7.c.a(deliveryTimeFragment, this.b.g());
            aa.G.a(deliveryTimeFragment, (d) this.a.V.get());
            aa.G.d(deliveryTimeFragment, (PhotoScreenStore) this.b.t.get());
            aa.G.c(deliveryTimeFragment, (h3) this.b.u.get());
            aa.G.b(deliveryTimeFragment, (p069w7.U) this.a.k1.get());
            return deliveryTimeFragment;
        }

        @Override // dagger.android.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(DeliveryTimeFragment deliveryTimeFragment) {
            c(deliveryTimeFragment);
        }

        private E(C2186a c2186a, J1 j1, DeliveryTimeFragment deliveryTimeFragment) {
            this.c = this;
            this.a = c2186a;
            this.b = j1;
        }
    }

    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class E0 implements M6.a {
        private final C2186a a;

        @Override // dagger.android.a.InterfaceC0080a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public M6 a(JoinGroupIdActivity joinGroupIdActivity) {
            g.b(joinGroupIdActivity);
            return new F0(this.a, new C1787q2(), joinGroupIdActivity);
        }

        private E0(C2186a c2186a) {
            this.a = c2186a;
        }
    }

    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class E1 implements InterfaceC1853x6.a {
        private final C2186a a;

        @Override // dagger.android.a.InterfaceC0080a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public InterfaceC1853x6 a(ParkInformationActivity parkInformationActivity) {
            g.b(parkInformationActivity);
            return new F1(this.a, new C1824u4(), parkInformationActivity);
        }

        private E1(C2186a c2186a) {
            this.a = c2186a;
        }
    }

    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class E2 implements F5 {
        private final C2186a a;
        private final C2314y2 b;
        private final E2 c;

        /* JADX WARN: Multi-variable type inference failed */
        private PriorityPassFacilityDetailFragment c(PriorityPassFacilityDetailFragment priorityPassFacilityDetailFragment) {
            p012e7.c.a(priorityPassFacilityDetailFragment, this.b.k());
            N8.f.a(priorityPassFacilityDetailFragment, (FacilityDetailScreenStore) this.b.r.get());
            ja.O.a(priorityPassFacilityDetailFragment, (x8.q3) this.b.n.get());
            ja.O.d(priorityPassFacilityDetailFragment, (PriorityPassScreenStore) this.b.l.get());
            ja.O.b(priorityPassFacilityDetailFragment, (d) this.a.V.get());
            ja.O.c(priorityPassFacilityDetailFragment, (p069w7.U) this.a.k1.get());
            return priorityPassFacilityDetailFragment;
        }

        @Override // dagger.android.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(PriorityPassFacilityDetailFragment priorityPassFacilityDetailFragment) {
            c(priorityPassFacilityDetailFragment);
        }

        private E2(C2186a c2186a, C2314y2 c2314y2, PriorityPassFacilityDetailFragment priorityPassFacilityDetailFragment) {
            this.c = this;
            this.a = c2186a;
            this.b = c2314y2;
        }
    }

    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class E3 implements InterfaceC1747l7.a {
        private final C2186a a;

        @Override // dagger.android.a.InterfaceC0080a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public InterfaceC1747l7 a(Tvc2WebViewActivity tvc2WebViewActivity) {
            g.b(tvc2WebViewActivity);
            return new F3(this.a, new J7(), tvc2WebViewActivity);
        }

        private E3(C2186a c2186a) {
            this.a = c2186a;
        }
    }

    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class F implements C6.a {
        private final C2186a a;

        @Override // dagger.android.a.InterfaceC0080a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public C6 a(DetailActivity detailActivity) {
            g.b(detailActivity);
            return new G(this.a, detailActivity);
        }

        private F(C2186a c2186a) {
            this.a = c2186a;
        }
    }

    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class F0 implements M6 {
        private final C2186a a;
        private final F0 b;
        private h<androidx.lifecycle.I> c;
        private h<JoinGroupIdActivity> d;
        private h e;
        private h<androidx.lifecycle.K.b> f;
        private h<JoinGroupIdStore> g;
        private h<x8.I0> h;

        private void b(C1787q2 c1787q2, JoinGroupIdActivity joinGroupIdActivity) {
            this.c = p015f7.c.c(C1813t2.a(c1787q2, this.a.V));
            this.d = e.a(joinGroupIdActivity);
            f fVarB = f.b(2).c(BaseScreenStore.class, this.a.W).c(JoinGroupIdStore.class, this.c).b();
            this.e = fVarB;
            jp.tokyodisneyresort.portalapp.di.modules.B0 b0A = jp.tokyodisneyresort.portalapp.di.modules.B0.a(fVarB);
            this.f = b0A;
            this.g = p015f7.c.c(C1804s2.a(c1787q2, this.d, b0A));
            this.h = p015f7.c.c(C1795r2.a(c1787q2, this.a.O1));
        }

        /* JADX WARN: Multi-variable type inference failed */
        private JoinGroupIdActivity d(JoinGroupIdActivity joinGroupIdActivity) {
            r0.m(joinGroupIdActivity, f());
            r0.f(joinGroupIdActivity, this.a.u1());
            r0.a(joinGroupIdActivity, (d) this.a.V.get());
            r0.k(joinGroupIdActivity, (NewsStoreWrapper) this.a.N0.get());
            r0.i(joinGroupIdActivity, (x8.R2) this.a.Q0.get());
            r0.j(joinGroupIdActivity, (q) this.a.R0.get());
            r0.d(joinGroupIdActivity, (BaseFastPassStoreWrapper) this.a.S0.get());
            r0.b(joinGroupIdActivity, (x8.d) this.a.e1.get());
            r0.c(joinGroupIdActivity, (q) this.a.f1.get());
            r0.e(joinGroupIdActivity, this.a.u1());
            r0.h(joinGroupIdActivity, (LocationStoreWrapper) this.a.g1.get());
            r0.l(joinGroupIdActivity, (UserStoreWrapper) this.a.h1.get());
            r0.g(joinGroupIdActivity, (p069w7.U) this.a.k1.get());
            va.h.b(joinGroupIdActivity, this.a.v1());
            va.h.c(joinGroupIdActivity, (d) this.a.V.get());
            va.h.d(joinGroupIdActivity, this.g.get());
            va.h.a(joinGroupIdActivity, this.h.get());
            return joinGroupIdActivity;
        }

        private Map<Class<? extends androidx.lifecycle.I>, b<androidx.lifecycle.I>> e() {
            return AbstractC1926u.n(BaseScreenStore.class, this.a.W, JoinGroupIdStore.class, this.c);
        }

        private androidx.lifecycle.K.b f() {
            return jp.tokyodisneyresort.portalapp.di.modules.B0.c(e());
        }

        @Override // dagger.android.a
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void a(JoinGroupIdActivity joinGroupIdActivity) {
            d(joinGroupIdActivity);
        }

        private F0(C2186a c2186a, C1787q2 c1787q2, JoinGroupIdActivity joinGroupIdActivity) {
            this.b = this;
            this.a = c2186a;
            b(c1787q2, joinGroupIdActivity);
        }
    }

    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class F1 implements InterfaceC1853x6 {
        private final C2186a a;
        private final F1 b;
        private h<androidx.lifecycle.I> c;
        private h<ParkInformationActivity> d;
        private h e;
        private h<androidx.lifecycle.K.b> f;
        private h<ParkInfoScreenStore> g;
        private h<e3> h;

        private void b(C1824u4 c1824u4, ParkInformationActivity parkInformationActivity) {
            this.c = p015f7.c.c(C1851x4.a(c1824u4, this.a.V));
            this.d = e.a(parkInformationActivity);
            f fVarB = f.b(2).c(BaseScreenStore.class, this.a.W).c(ParkInfoScreenStore.class, this.c).b();
            this.e = fVarB;
            jp.tokyodisneyresort.portalapp.di.modules.B0 b0A = jp.tokyodisneyresort.portalapp.di.modules.B0.a(fVarB);
            this.f = b0A;
            this.g = p015f7.c.c(C1842w4.a(c1824u4, this.d, b0A));
            this.h = p015f7.c.c(C1833v4.a(c1824u4, this.a.z1, this.a.D1, this.a.r1, this.a.I0, this.a.v0));
        }

        /* JADX WARN: Multi-variable type inference failed */
        private ParkInformationActivity d(ParkInformationActivity parkInformationActivity) {
            r0.m(parkInformationActivity, f());
            r0.f(parkInformationActivity, this.a.u1());
            r0.a(parkInformationActivity, (d) this.a.V.get());
            r0.k(parkInformationActivity, (NewsStoreWrapper) this.a.N0.get());
            r0.i(parkInformationActivity, (x8.R2) this.a.Q0.get());
            r0.j(parkInformationActivity, (q) this.a.R0.get());
            r0.d(parkInformationActivity, (BaseFastPassStoreWrapper) this.a.S0.get());
            r0.b(parkInformationActivity, (x8.d) this.a.e1.get());
            r0.c(parkInformationActivity, (q) this.a.f1.get());
            r0.e(parkInformationActivity, this.a.u1());
            r0.h(parkInformationActivity, (LocationStoreWrapper) this.a.g1.get());
            r0.l(parkInformationActivity, (UserStoreWrapper) this.a.h1.get());
            r0.g(parkInformationActivity, (p069w7.U) this.a.k1.get());
            O9.N.a(parkInformationActivity, (d) this.a.V.get());
            O9.N.c(parkInformationActivity, this.g.get());
            O9.N.b(parkInformationActivity, this.h.get());
            return parkInformationActivity;
        }

        private Map<Class<? extends androidx.lifecycle.I>, b<androidx.lifecycle.I>> e() {
            return AbstractC1926u.n(BaseScreenStore.class, this.a.W, ParkInfoScreenStore.class, this.c);
        }

        private androidx.lifecycle.K.b f() {
            return jp.tokyodisneyresort.portalapp.di.modules.B0.c(e());
        }

        @Override // dagger.android.a
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void a(ParkInformationActivity parkInformationActivity) {
            d(parkInformationActivity);
        }

        private F1(C2186a c2186a, C1824u4 c1824u4, ParkInformationActivity parkInformationActivity) {
            this.b = this;
            this.a = c2186a;
            b(c1824u4, parkInformationActivity);
        }
    }

    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class F2 implements G5.a {
        private final C2186a a;
        private final C2314y2 b;

        @Override // dagger.android.a.InterfaceC0080a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public G5 a(PriorityPassFacilitySelectFragment priorityPassFacilitySelectFragment) {
            g.b(priorityPassFacilitySelectFragment);
            return new G2(this.a, this.b, priorityPassFacilitySelectFragment);
        }

        private F2(C2186a c2186a, C2314y2 c2314y2) {
            this.a = c2186a;
            this.b = c2314y2;
        }
    }

    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class F3 implements InterfaceC1747l7 {
        private final C2186a a;
        private final F3 b;
        private h<androidx.lifecycle.I> c;
        private h<Tvc2WebViewActivity> d;
        private h e;
        private h<androidx.lifecycle.K.b> f;
        private h<Tvc2WebViewScreenStore> g;
        private h<O3> h;

        private void b(J7 j9, Tvc2WebViewActivity tvc2WebViewActivity) {
            this.c = p015f7.c.c(K7.a(j9, this.a.V));
            this.d = e.a(tvc2WebViewActivity);
            f fVarB = f.b(2).c(BaseScreenStore.class, this.a.W).c(Tvc2WebViewScreenStore.class, this.c).b();
            this.e = fVarB;
            jp.tokyodisneyresort.portalapp.di.modules.B0 b0A = jp.tokyodisneyresort.portalapp.di.modules.B0.a(fVarB);
            this.f = b0A;
            this.g = p015f7.c.c(M7.a(j9, this.d, b0A));
            this.h = p015f7.c.c(L7.a(j9, this.a.i0));
        }

        /* JADX WARN: Multi-variable type inference failed */
        private Tvc2WebViewActivity d(Tvc2WebViewActivity tvc2WebViewActivity) {
            r0.m(tvc2WebViewActivity, f());
            r0.f(tvc2WebViewActivity, this.a.u1());
            r0.a(tvc2WebViewActivity, (d) this.a.V.get());
            r0.k(tvc2WebViewActivity, (NewsStoreWrapper) this.a.N0.get());
            r0.i(tvc2WebViewActivity, (x8.R2) this.a.Q0.get());
            r0.j(tvc2WebViewActivity, (q) this.a.R0.get());
            r0.d(tvc2WebViewActivity, (BaseFastPassStoreWrapper) this.a.S0.get());
            r0.b(tvc2WebViewActivity, (x8.d) this.a.e1.get());
            r0.c(tvc2WebViewActivity, (q) this.a.f1.get());
            r0.e(tvc2WebViewActivity, this.a.u1());
            r0.h(tvc2WebViewActivity, (LocationStoreWrapper) this.a.g1.get());
            r0.l(tvc2WebViewActivity, (UserStoreWrapper) this.a.h1.get());
            r0.g(tvc2WebViewActivity, (p069w7.U) this.a.k1.get());
            wa.s1.c(tvc2WebViewActivity, this.g.get());
            wa.s1.a(tvc2WebViewActivity, this.h.get());
            wa.s1.b(tvc2WebViewActivity, (d) this.a.V.get());
            return tvc2WebViewActivity;
        }

        private Map<Class<? extends androidx.lifecycle.I>, b<androidx.lifecycle.I>> e() {
            return AbstractC1926u.n(BaseScreenStore.class, this.a.W, Tvc2WebViewScreenStore.class, this.c);
        }

        private androidx.lifecycle.K.b f() {
            return jp.tokyodisneyresort.portalapp.di.modules.B0.c(e());
        }

        @Override // dagger.android.a
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void a(Tvc2WebViewActivity tvc2WebViewActivity) {
            d(tvc2WebViewActivity);
        }

        private F3(C2186a c2186a, J7 j9, Tvc2WebViewActivity tvc2WebViewActivity) {
            this.b = this;
            this.a = c2186a;
            b(j9, tvc2WebViewActivity);
        }
    }

    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class G implements C6 {
        private final C2186a a;
        private final G b;

        /* JADX WARN: Multi-variable type inference failed */
        private DetailActivity c(DetailActivity detailActivity) {
            r0.m(detailActivity, this.a.L1());
            r0.f(detailActivity, this.a.u1());
            r0.a(detailActivity, (d) this.a.V.get());
            r0.k(detailActivity, (NewsStoreWrapper) this.a.N0.get());
            r0.i(detailActivity, (x8.R2) this.a.Q0.get());
            r0.j(detailActivity, (q) this.a.R0.get());
            r0.d(detailActivity, (BaseFastPassStoreWrapper) this.a.S0.get());
            r0.b(detailActivity, (x8.d) this.a.e1.get());
            r0.c(detailActivity, (q) this.a.f1.get());
            r0.e(detailActivity, this.a.u1());
            r0.h(detailActivity, (LocationStoreWrapper) this.a.g1.get());
            r0.l(detailActivity, (UserStoreWrapper) this.a.h1.get());
            r0.g(detailActivity, (p069w7.U) this.a.k1.get());
            k0.a(detailActivity, (o4) this.a.P1.get());
            k0.b(detailActivity, (q) this.a.Q1.get());
            return detailActivity;
        }

        @Override // dagger.android.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(DetailActivity detailActivity) {
            c(detailActivity);
        }

        private G(C2186a c2186a, DetailActivity detailActivity) {
            this.b = this;
            this.a = c2186a;
        }
    }

    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class G0 implements j {
        private final C2186a a;
        private final G0 b;
        private h<ListModeStoreWrapper> c;
        private h<x8.R0> d;
        private h<q<D8.q>> e;

        private void b(C1822u2 c1822u2) {
            this.c = p015f7.c.c(C1849x2.a(c1822u2));
            this.d = p015f7.c.c(C1840w2.a(c1822u2, this.a.I0));
            this.e = p015f7.c.c(C1831v2.a(c1822u2, this.c));
        }

        /* JADX WARN: Multi-variable type inference failed */
        private ListModeView c(ListModeView listModeView) {
            jp.tokyodisneyresort.portalapp.ui.main.list.u.f(listModeView, this.c.get());
            jp.tokyodisneyresort.portalapp.ui.main.list.u.a(listModeView, this.d.get());
            jp.tokyodisneyresort.portalapp.ui.main.list.u.b(listModeView, this.e.get());
            jp.tokyodisneyresort.portalapp.ui.main.list.u.e(listModeView, (LocationStoreWrapper) this.a.g1.get());
            jp.tokyodisneyresort.portalapp.ui.main.list.u.c(listModeView, (FilterStoreWrapper) this.a.n1.get());
            jp.tokyodisneyresort.portalapp.ui.main.list.u.d(listModeView, (p069w7.U) this.a.k1.get());
            return listModeView;
        }

        @Override // p077y7.j
        public void a(ListModeView listModeView) {
            c(listModeView);
        }

        private G0(C2186a c2186a, C1822u2 c1822u2) {
            this.b = this;
            this.a = c2186a;
            b(c1822u2);
        }
    }

    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class G1 implements S4.a {
        private final C2186a a;
        private final J1 b;

        @Override // dagger.android.a.InterfaceC0080a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public S4 a(PaymentMethodsChangeFragment paymentMethodsChangeFragment) {
            g.b(paymentMethodsChangeFragment);
            return new H1(this.a, this.b, paymentMethodsChangeFragment);
        }

        private G1(C2186a c2186a, J1 j1) {
            this.a = c2186a;
            this.b = j1;
        }
    }

    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class G2 implements G5 {
        private final C2186a a;
        private final C2314y2 b;
        private final G2 c;

        /* JADX WARN: Multi-variable type inference failed */
        private PriorityPassFacilitySelectFragment c(PriorityPassFacilitySelectFragment priorityPassFacilitySelectFragment) {
            p012e7.c.a(priorityPassFacilitySelectFragment, this.b.k());
            l.a(priorityPassFacilitySelectFragment, (FacilitySelectScreenStore) this.b.q.get());
            ja.W.a(priorityPassFacilitySelectFragment, (x8.q3) this.b.n.get());
            ja.W.e(priorityPassFacilitySelectFragment, (PriorityPassScreenStore) this.b.l.get());
            ja.W.b(priorityPassFacilitySelectFragment, (d) this.a.V.get());
            ja.W.c(priorityPassFacilitySelectFragment, (p069w7.U) this.a.k1.get());
            ja.W.d(priorityPassFacilitySelectFragment, (LocationStoreWrapper) this.a.g1.get());
            return priorityPassFacilitySelectFragment;
        }

        @Override // dagger.android.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(PriorityPassFacilitySelectFragment priorityPassFacilitySelectFragment) {
            c(priorityPassFacilitySelectFragment);
        }

        private G2(C2186a c2186a, C2314y2 c2314y2, PriorityPassFacilitySelectFragment priorityPassFacilitySelectFragment) {
            this.c = this;
            this.a = c2186a;
            this.b = c2314y2;
        }
    }

    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class G3 implements InterfaceC1762n4.a {
        private final C2186a a;
        private final C2273o1 b;

        @Override // dagger.android.a.InterfaceC0080a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public InterfaceC1762n4 a(UnLockTutorialFragment unLockTutorialFragment) {
            g.b(unLockTutorialFragment);
            return new H3(this.a, this.b, unLockTutorialFragment);
        }

        private G3(C2186a c2186a, C2273o1 c2273o1) {
            this.a = c2186a;
            this.b = c2273o1;
        }
    }

    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class H implements D6.a {
        private final C2186a a;

        @Override // dagger.android.a.InterfaceC0080a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public D6 a(DetailMapActivity detailMapActivity) {
            g.b(detailMapActivity);
            return new I(this.a, new jp.tokyodisneyresort.portalapp.di.modules.S0(), detailMapActivity);
        }

        private H(C2186a c2186a) {
            this.a = c2186a;
        }
    }

    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class H0 implements z7.f.a {
        private final C2186a a;
        private final O0 b;

        @Override // dagger.android.a.InterfaceC0080a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public p081z7.f a(r9.O o) {
            g.b(o);
            return new I0(this.a, this.b, new a(), o);
        }

        private H0(C2186a c2186a, O0 o0) {
            this.a = c2186a;
            this.b = o0;
        }
    }

    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class H1 implements S4 {
        private final C2186a a;
        private final J1 b;
        private final H1 c;

        /* JADX WARN: Multi-variable type inference failed */
        private PaymentMethodsChangeFragment c(PaymentMethodsChangeFragment paymentMethodsChangeFragment) {
            p012e7.c.a(paymentMethodsChangeFragment, this.b.g());
            S9.B.a(paymentMethodsChangeFragment, (d) this.a.V.get());
            S9.B.d(paymentMethodsChangeFragment, (PhotoScreenStore) this.b.t.get());
            S9.B.c(paymentMethodsChangeFragment, (h3) this.b.u.get());
            S9.B.b(paymentMethodsChangeFragment, (p069w7.U) this.a.k1.get());
            return paymentMethodsChangeFragment;
        }

        @Override // dagger.android.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(PaymentMethodsChangeFragment paymentMethodsChangeFragment) {
            c(paymentMethodsChangeFragment);
        }

        private H1(C2186a c2186a, J1 j1, PaymentMethodsChangeFragment paymentMethodsChangeFragment) {
            this.c = this;
            this.a = c2186a;
            this.b = j1;
        }
    }

    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class H2 implements H5.a {
        private final C2186a a;
        private final C2314y2 b;

        @Override // dagger.android.a.InterfaceC0080a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public H5 a(PriorityPassTicketSelectFragment priorityPassTicketSelectFragment) {
            g.b(priorityPassTicketSelectFragment);
            return new I2(this.a, this.b, priorityPassTicketSelectFragment);
        }

        private H2(C2186a c2186a, C2314y2 c2314y2) {
            this.a = c2186a;
            this.b = c2314y2;
        }
    }

    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class H3 implements InterfaceC1762n4 {
        private final C2186a a;
        private final C2273o1 b;
        private final H3 c;

        private UnLockTutorialFragment c(UnLockTutorialFragment unLockTutorialFragment) {
            p012e7.c.a(unLockTutorialFragment, this.b.f());
            return unLockTutorialFragment;
        }

        @Override // dagger.android.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(UnLockTutorialFragment unLockTutorialFragment) {
            c(unLockTutorialFragment);
        }

        private H3(C2186a c2186a, C2273o1 c2273o1, UnLockTutorialFragment unLockTutorialFragment) {
            this.c = this;
            this.a = c2186a;
            this.b = c2273o1;
        }
    }

    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class I implements D6 {
        private final C2186a a;
        private final I b;
        private h<androidx.lifecycle.I> c;
        private h<DetailMapActivity> d;
        private h e;
        private h<androidx.lifecycle.K.b> f;
        private h<DetailMapScreenStore> g;
        private h<y> h;

        private void b(jp.tokyodisneyresort.portalapp.di.modules.S0 s0, DetailMapActivity detailMapActivity) {
            this.c = p015f7.c.c(jp.tokyodisneyresort.portalapp.di.modules.V0.a(s0, this.a.V));
            this.d = e.a(detailMapActivity);
            f fVarB = f.b(2).c(BaseScreenStore.class, this.a.W).c(DetailMapScreenStore.class, this.c).b();
            this.e = fVarB;
            jp.tokyodisneyresort.portalapp.di.modules.B0 b0A = jp.tokyodisneyresort.portalapp.di.modules.B0.a(fVarB);
            this.f = b0A;
            this.g = p015f7.c.c(jp.tokyodisneyresort.portalapp.di.modules.U0.a(s0, this.d, b0A));
            this.h = p015f7.c.c(jp.tokyodisneyresort.portalapp.di.modules.T0.a(s0, this.a.I0, this.a.D1, this.a.l2, this.a.g1));
        }

        /* JADX WARN: Multi-variable type inference failed */
        private DetailMapActivity d(DetailMapActivity detailMapActivity) {
            r0.m(detailMapActivity, f());
            r0.f(detailMapActivity, this.a.u1());
            r0.a(detailMapActivity, (d) this.a.V.get());
            r0.k(detailMapActivity, (NewsStoreWrapper) this.a.N0.get());
            r0.i(detailMapActivity, (x8.R2) this.a.Q0.get());
            r0.j(detailMapActivity, (q) this.a.R0.get());
            r0.d(detailMapActivity, (BaseFastPassStoreWrapper) this.a.S0.get());
            r0.b(detailMapActivity, (x8.d) this.a.e1.get());
            r0.c(detailMapActivity, (q) this.a.f1.get());
            r0.e(detailMapActivity, this.a.u1());
            r0.h(detailMapActivity, (LocationStoreWrapper) this.a.g1.get());
            r0.l(detailMapActivity, (UserStoreWrapper) this.a.h1.get());
            r0.g(detailMapActivity, (p069w7.U) this.a.k1.get());
            jp.tokyodisneyresort.portalapp.ui.details.map.C.b(detailMapActivity, (d) this.a.V.get());
            jp.tokyodisneyresort.portalapp.ui.details.map.C.e(detailMapActivity, this.g.get());
            jp.tokyodisneyresort.portalapp.ui.details.map.C.a(detailMapActivity, this.h.get());
            jp.tokyodisneyresort.portalapp.ui.details.map.C.c(detailMapActivity, (s1) this.a.s1.get());
            jp.tokyodisneyresort.portalapp.ui.details.map.C.d(detailMapActivity, (q) this.a.t1.get());
            return detailMapActivity;
        }

        private Map<Class<? extends androidx.lifecycle.I>, b<androidx.lifecycle.I>> e() {
            return AbstractC1926u.n(BaseScreenStore.class, this.a.W, DetailMapScreenStore.class, this.c);
        }

        private androidx.lifecycle.K.b f() {
            return jp.tokyodisneyresort.portalapp.di.modules.B0.c(e());
        }

        @Override // dagger.android.a
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void a(DetailMapActivity detailMapActivity) {
            d(detailMapActivity);
        }

        private I(C2186a c2186a, jp.tokyodisneyresort.portalapp.di.modules.S0 s0, DetailMapActivity detailMapActivity) {
            this.b = this;
            this.a = c2186a;
            b(s0, detailMapActivity);
        }
    }

    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class I0 implements p081z7.f {
        private final C2186a a;
        private final O0 b;
        private final I0 c;
        private h<LoadingScreenStoreWrapper> d;
        private h<l1> e;
        private h<q<s>> f;

        private void b(a aVar, r9.O o) {
            this.d = p015f7.c.c(p081z7.d.a(aVar));
            this.e = p015f7.c.c(p081z7.c.a(aVar, this.a.Z, this.a.v0, this.a.V1, this.a.I1, this.a.I0, this.a.z1, this.a.r1, this.a.S1, this.a.D1, this.a.K1, this.a.Z0, this.a.M0, this.a.Y1, this.a.s0, this.a.L1, this.a.O1, this.a.x0, this.a.D0, this.a.B1, this.a.k1));
            this.f = p015f7.c.c(p081z7.b.a(aVar, this.d));
        }

        private r9.O d(r9.O o) {
            p012e7.c.a(o, this.b.g());
            r9.P.d(o, (d) this.a.V.get());
            r9.P.h(o, (MainScreenStore) this.b.i.get());
            r9.P.g(o, (x8.G1) this.b.j.get());
            r9.P.j(o, (o4) this.a.P1.get());
            r9.P.k(o, (UserStoreWrapper) this.a.h1.get());
            r9.P.c(o, (q) this.a.Q1.get());
            r9.P.i(o, this.d.get());
            r9.P.a(o, this.e.get());
            r9.P.b(o, this.f.get());
            r9.P.e(o, (s1) this.a.s1.get());
            r9.P.f(o, (q) this.a.t1.get());
            return o;
        }

        @Override // dagger.android.a
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void a(r9.O o) {
            d(o);
        }

        private I0(C2186a c2186a, O0 o0, a aVar, r9.O o) {
            this.c = this;
            this.a = c2186a;
            this.b = o0;
            b(aVar, o);
        }
    }

    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class I1 implements X6.a {
        private final C2186a a;

        @Override // dagger.android.a.InterfaceC0080a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public X6 a(PhotoActivity photoActivity) {
            g.b(photoActivity);
            return new J1(this.a, new I4(), photoActivity);
        }

        private I1(C2186a c2186a) {
            this.a = c2186a;
        }
    }

    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class I2 implements H5 {
        private final C2186a a;
        private final C2314y2 b;
        private final I2 c;

        /* JADX WARN: Multi-variable type inference failed */
        private PriorityPassTicketSelectFragment c(PriorityPassTicketSelectFragment priorityPassTicketSelectFragment) {
            p012e7.c.a(priorityPassTicketSelectFragment, this.b.k());
            P8.u.b(priorityPassTicketSelectFragment, (TicketSelectScreenStore) this.b.o.get());
            P8.u.a(priorityPassTicketSelectFragment, (y8.b) this.b.p.get());
            ja.Y.a(priorityPassTicketSelectFragment, (d) this.a.V.get());
            ja.Y.b(priorityPassTicketSelectFragment, (p069w7.U) this.a.k1.get());
            return priorityPassTicketSelectFragment;
        }

        @Override // dagger.android.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(PriorityPassTicketSelectFragment priorityPassTicketSelectFragment) {
            c(priorityPassTicketSelectFragment);
        }

        private I2(C2186a c2186a, C2314y2 c2314y2, PriorityPassTicketSelectFragment priorityPassTicketSelectFragment) {
            this.c = this;
            this.a = c2186a;
            this.b = c2314y2;
        }
    }

    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class I3 implements InterfaceC1756m7.a {
        private final C2186a a;

        @Override // dagger.android.a.InterfaceC0080a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public InterfaceC1756m7 a(UseDateSelectActivity useDateSelectActivity) {
            g.b(useDateSelectActivity);
            return new J3(this.a, new N7(), useDateSelectActivity);
        }

        private I3(C2186a c2186a) {
            this.a = c2186a;
        }
    }

    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class J implements e {
        private final C2186a a;
        private final J b;
        private h<DetailScreenStoreWrapper> c;
        private h<x8.D> d;
        private h<q<D8.e>> e;

        private void b(jp.tokyodisneyresort.portalapp.di.modules.W0 w0) {
            this.c = p015f7.c.c(jp.tokyodisneyresort.portalapp.di.modules.Z0.a(w0));
            this.d = p015f7.c.c(jp.tokyodisneyresort.portalapp.di.modules.Y0.a(w0, this.a.I0, this.a.v0));
            this.e = p015f7.c.c(jp.tokyodisneyresort.portalapp.di.modules.X0.a(w0, this.c));
        }

        /* JADX WARN: Multi-variable type inference failed */
        private jp.tokyodisneyresort.portalapp.ui.details.u c(jp.tokyodisneyresort.portalapp.ui.details.u uVar) {
            v.c(uVar, this.c.get());
            v.a(uVar, this.d.get());
            v.b(uVar, this.e.get());
            v.e(uVar, (LocationStoreWrapper) this.a.g1.get());
            v.f(uVar, (UserStoreWrapper) this.a.h1.get());
            v.d(uVar, (p069w7.U) this.a.k1.get());
            return uVar;
        }

        @Override // p077y7.e
        public void a(jp.tokyodisneyresort.portalapp.ui.details.u uVar) {
            c(uVar);
        }

        private J(C2186a c2186a, jp.tokyodisneyresort.portalapp.di.modules.W0 w0) {
            this.b = this;
            this.a = c2186a;
            b(w0);
        }
    }

    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class J0 implements InterfaceC1835v6.a {
        private final C2186a a;

        @Override // dagger.android.a.InterfaceC0080a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public InterfaceC1835v6 a(LoginActivity loginActivity) {
            g.b(loginActivity);
            return new K0(this.a, new C1858y2(), loginActivity);
        }

        private J0(C2186a c2186a) {
            this.a = c2186a;
        }
    }

    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class J1 implements X6 {
        private final C2186a a;
        private final J1 b;
        private p015f7.h<androidx.lifecycle.I> c;
        private p015f7.h<T4.a> d;
        private p015f7.h<V4.a> e;
        private p015f7.h<P4.a> f;
        private p015f7.h<K4.a> g;
        private p015f7.h<R4.a> h;
        private p015f7.h<M4.a> i;
        private p015f7.h<S4.a> j;
        private p015f7.h<L4.a> k;
        private p015f7.h<N4.a> l;
        private p015f7.h<J4.a> m;
        private p015f7.h<O4.a> n;
        private p015f7.h<U4.a> o;
        private p015f7.h<Q4.a> p;
        private p015f7.h<PhotoActivity> q;
        private p015f7.h r;
        private p015f7.h<androidx.lifecycle.K.b> s;
        private p015f7.h<PhotoScreenStore> t;
        private p015f7.h<h3> u;

        /* JADX INFO: compiled from: DaggerApplicationComponent.java */
        class a implements p015f7.h<J4.a> {
            a() {
            }

            @Override // p042o7.b
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public J4.a get() {
                return new C2237h(J1.this.a, J1.this.b);
            }
        }

        /* JADX INFO: compiled from: DaggerApplicationComponent.java */
        class b implements p015f7.h<O4.a> {
            b() {
            }

            @Override // p042o7.b
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public O4.a get() {
                return new C2301v1(J1.this.a, J1.this.b);
            }
        }

        /* JADX INFO: renamed from: y7.c$J1$c, reason: collision with other inner class name */
        /* JADX INFO: compiled from: DaggerApplicationComponent.java */
        class C0126c implements p015f7.h<U4.a> {
            C0126c() {
            }

            @Override // p042o7.b
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public U4.a get() {
                return new U1(J1.this.a, J1.this.b);
            }
        }

        /* JADX INFO: compiled from: DaggerApplicationComponent.java */
        class d implements p015f7.h<Q4.a> {
            d() {
            }

            @Override // p042o7.b
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Q4.a get() {
                return new C2317z1(J1.this.a, J1.this.b);
            }
        }

        /* JADX INFO: compiled from: DaggerApplicationComponent.java */
        class e implements p015f7.h<T4.a> {
            e() {
            }

            @Override // p042o7.b
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public T4.a get() {
                return new M1(J1.this.a, J1.this.b);
            }
        }

        /* JADX INFO: compiled from: DaggerApplicationComponent.java */
        class f implements p015f7.h<V4.a> {
            f() {
            }

            @Override // p042o7.b
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public V4.a get() {
                return new C2207a3(J1.this.a, J1.this.b);
            }
        }

        /* JADX INFO: compiled from: DaggerApplicationComponent.java */
        class g implements p015f7.h<P4.a> {
            g() {
            }

            @Override // p042o7.b
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public P4.a get() {
                return new C2309x1(J1.this.a, J1.this.b);
            }
        }

        /* JADX INFO: compiled from: DaggerApplicationComponent.java */
        class h implements p015f7.h<K4.a> {
            h() {
            }

            @Override // p042o7.b
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public K4.a get() {
                return new C2287s(J1.this.a, J1.this.b);
            }
        }

        /* JADX INFO: compiled from: DaggerApplicationComponent.java */
        class i implements p015f7.h<R4.a> {
            i() {
            }

            @Override // p042o7.b
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public R4.a get() {
                return new B1(J1.this.a, J1.this.b);
            }
        }

        /* JADX INFO: compiled from: DaggerApplicationComponent.java */
        class j implements p015f7.h<M4.a> {
            j() {
            }

            @Override // p042o7.b
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public M4.a get() {
                return new B(J1.this.a, J1.this.b);
            }
        }

        /* JADX INFO: compiled from: DaggerApplicationComponent.java */
        class k implements p015f7.h<S4.a> {
            k() {
            }

            @Override // p042o7.b
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public S4.a get() {
                return new G1(J1.this.a, J1.this.b);
            }
        }

        /* JADX INFO: compiled from: DaggerApplicationComponent.java */
        class l implements p015f7.h<L4.a> {
            l() {
            }

            @Override // p042o7.b
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public L4.a get() {
                return new C2303w(J1.this.a, J1.this.b);
            }
        }

        /* JADX INFO: compiled from: DaggerApplicationComponent.java */
        class m implements p015f7.h<N4.a> {
            m() {
            }

            @Override // p042o7.b
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public N4.a get() {
                return new D(J1.this.a, J1.this.b);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public DispatchingAndroidInjector<Object> g() {
            return dagger.android.b.a(k(), AbstractC1926u.l());
        }

        private void h(I4 i4, PhotoActivity photoActivity) {
            this.c = p015f7.c.c(Y4.a(i4, this.a.V));
            this.d = new e();
            this.e = new f();
            this.f = new g();
            this.g = new h();
            this.h = new i();
            this.i = new j();
            this.j = new k();
            this.k = new l();
            this.l = new m();
            this.m = new a();
            this.n = new b();
            this.o = new C0126c();
            this.p = new d();
            this.q = p015f7.e.a(photoActivity);
            p015f7.f fVarB = p015f7.f.b(2).c(BaseScreenStore.class, this.a.W).c(PhotoScreenStore.class, this.c).b();
            this.r = fVarB;
            jp.tokyodisneyresort.portalapp.di.modules.B0 b0A = jp.tokyodisneyresort.portalapp.di.modules.B0.a(fVarB);
            this.s = b0A;
            this.t = p015f7.c.c(X4.a(i4, this.q, b0A));
            this.u = p015f7.c.c(W4.a(i4, this.a.M0, this.a.f2, this.a.B1, this.a.i2, this.a.j2, this.a.k2));
        }

        /* JADX WARN: Multi-variable type inference failed */
        private PhotoActivity j(PhotoActivity photoActivity) {
            r0.m(photoActivity, m());
            r0.f(photoActivity, this.a.u1());
            r0.a(photoActivity, (w8.d) this.a.V.get());
            r0.k(photoActivity, (NewsStoreWrapper) this.a.N0.get());
            r0.i(photoActivity, (x8.R2) this.a.Q0.get());
            r0.j(photoActivity, (q) this.a.R0.get());
            r0.d(photoActivity, (BaseFastPassStoreWrapper) this.a.S0.get());
            r0.b(photoActivity, (x8.d) this.a.e1.get());
            r0.c(photoActivity, (q) this.a.f1.get());
            r0.e(photoActivity, this.a.u1());
            r0.h(photoActivity, (LocationStoreWrapper) this.a.g1.get());
            r0.l(photoActivity, (UserStoreWrapper) this.a.h1.get());
            r0.g(photoActivity, (p069w7.U) this.a.k1.get());
            P9.g.a(photoActivity, g());
            P9.g.b(photoActivity, (w8.d) this.a.V.get());
            P9.g.d(photoActivity, this.t.get());
            P9.g.c(photoActivity, this.u.get());
            return photoActivity;
        }

        private Map<Class<?>, p042o7.b<dagger.android.a.InterfaceC0080a<?>>> k() {
            return AbstractC1926u.b(58).f(DebugSettingsActivity.class, this.a.c).f(MainActivity.class, this.a.d).f(LoginActivity.class, this.a.e).f(LoginOneIDActivity.class, this.a.f).f(AvatarSelectActivity.class, this.a.g).f(TicketDetailActivity.class, this.a.h).f(ParkInformationActivity.class, this.a.i).f(NewsListActivity.class, this.a.j).f(PhotoKeyActivity.class, this.a.k).f(PhotoActivity.class, this.a.l).f(PhotoMapActivity.class, this.a.m).f(TicketQRScanActivity.class, this.a.n).f(EntryRequestActivity.class, this.a.o).f(EntryRequestInfoActivity.class, this.a.p).f(RefactoredFastPassActivity.class, this.a.q).f(PriorityPassActivity.class, this.a.r).f(OnlineCheckInActivity.class, this.a.s).f(PushLoadingActivity.class, this.a.t).f(DetailActivity.class, this.a.u).f(DetailMapActivity.class, this.a.v).f(FacilityDetailActivity.class, this.a.w).f(ExperienceShareActivity.class, this.a.x).f(FutureMultiAssignActivity.class, this.a.y).f(TpsTicketSelectActivity.class, this.a.z).f(NicknameChangeActivity.class, this.a.A).f(NewsDetailActivity.class, this.a.B).f(TpsWebViewActivity.class, this.a.C).f(Tvc2WebViewActivity.class, this.a.D).f(UserSettingsActivity.class, this.a.E).f(M8.b.class, this.a.F).f(PurchaseHistoryActivity.class, this.a.G).f(PremierAccessActivity.class, this.a.H).f(RecommendFoodsDetailActivity.class, this.a.I).f(MobileOrderWebViewActivity.class, this.a.J).f(MobileOrderConflictActivity.class, this.a.K).f(MobileOrderTicketSelectActivity.class, this.a.L).f(MessageDetailActivity.class, this.a.M).f(MessageListActivity.class, this.a.N).f(FunderfulQRScanActivity.class, this.a.O).f(SpotLightDetailActivity.class, this.a.P).f(UseDateSelectActivity.class, this.a.Q).f(NotificationSettingsActivity.class, this.a.R).f(BrazeRoutingActivity.class, this.a.S).f(GoodsBarcodeScanActivity.class, this.a.T).f(JoinGroupIdActivity.class, this.a.U).f(PhotoListFragment.class, this.d).f(RideShotScanFragment.class, this.e).f(OrderConfirmationFragment.class, this.f).f(CdLabelFragment.class, this.g).f(OrderFixingFragment.class, this.h).f(DeliveryDestinationFragment.class, this.i).f(PaymentMethodsChangeFragment.class, this.j).f(ConvenienceStoreFragment.class, this.k).f(DeliveryTimeFragment.class, this.l).f(AuthorizeWebViewFragment.class, this.m).f(OrderCompleteFragment.class, this.n).f(PhotoPurchaseHistoryListFragment.class, this.o).f(OrderDetailFragment.class, this.p).a();
        }

        private Map<Class<? extends androidx.lifecycle.I>, p042o7.b<androidx.lifecycle.I>> l() {
            return AbstractC1926u.n(BaseScreenStore.class, this.a.W, PhotoScreenStore.class, this.c);
        }

        private androidx.lifecycle.K.b m() {
            return jp.tokyodisneyresort.portalapp.di.modules.B0.c(l());
        }

        @Override // dagger.android.a
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public void a(PhotoActivity photoActivity) {
            j(photoActivity);
        }

        private J1(C2186a c2186a, I4 i4, PhotoActivity photoActivity) {
            this.b = this;
            this.a = c2186a;
            h(i4, photoActivity);
        }
    }

    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class J2 implements InterfaceC1675d7.a {
        private final C2186a a;

        @Override // dagger.android.a.InterfaceC0080a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public InterfaceC1675d7 a(PurchaseHistoryActivity purchaseHistoryActivity) {
            g.b(purchaseHistoryActivity);
            return new K2(this.a, new P5(), purchaseHistoryActivity);
        }

        private J2(C2186a c2186a) {
            this.a = c2186a;
        }
    }

    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class J3 implements InterfaceC1756m7 {
        private final C2186a a;
        private final J3 b;
        private h<androidx.lifecycle.I> c;
        private h<UseDateSelectActivity> d;
        private h e;
        private h<androidx.lifecycle.K.b> f;
        private h<UseDateSelectScreenStore> g;
        private h<P3> h;

        private void b(N7 n9, UseDateSelectActivity useDateSelectActivity) {
            this.c = p015f7.c.c(Q7.a(n9, this.a.V));
            this.d = e.a(useDateSelectActivity);
            f fVarB = f.b(2).c(BaseScreenStore.class, this.a.W).c(UseDateSelectScreenStore.class, this.c).b();
            this.e = fVarB;
            jp.tokyodisneyresort.portalapp.di.modules.B0 b0A = jp.tokyodisneyresort.portalapp.di.modules.B0.a(fVarB);
            this.f = b0A;
            this.g = p015f7.c.c(P7.a(n9, this.d, b0A));
            this.h = p015f7.c.c(O7.a(n9, this.a.z1, this.a.D1, this.a.v0));
        }

        /* JADX WARN: Multi-variable type inference failed */
        private UseDateSelectActivity d(UseDateSelectActivity useDateSelectActivity) {
            r0.m(useDateSelectActivity, f());
            r0.f(useDateSelectActivity, this.a.u1());
            r0.a(useDateSelectActivity, (d) this.a.V.get());
            r0.k(useDateSelectActivity, (NewsStoreWrapper) this.a.N0.get());
            r0.i(useDateSelectActivity, (x8.R2) this.a.Q0.get());
            r0.j(useDateSelectActivity, (q) this.a.R0.get());
            r0.d(useDateSelectActivity, (BaseFastPassStoreWrapper) this.a.S0.get());
            r0.b(useDateSelectActivity, (x8.d) this.a.e1.get());
            r0.c(useDateSelectActivity, (q) this.a.f1.get());
            r0.e(useDateSelectActivity, this.a.u1());
            r0.h(useDateSelectActivity, (LocationStoreWrapper) this.a.g1.get());
            r0.l(useDateSelectActivity, (UserStoreWrapper) this.a.h1.get());
            r0.g(useDateSelectActivity, (p069w7.U) this.a.k1.get());
            ua.A.b(useDateSelectActivity, this.a.v1());
            ua.A.d(useDateSelectActivity, this.g.get());
            ua.A.a(useDateSelectActivity, this.h.get());
            ua.A.c(useDateSelectActivity, (d) this.a.V.get());
            return useDateSelectActivity;
        }

        private Map<Class<? extends androidx.lifecycle.I>, b<androidx.lifecycle.I>> e() {
            return AbstractC1926u.n(BaseScreenStore.class, this.a.W, UseDateSelectScreenStore.class, this.c);
        }

        private androidx.lifecycle.K.b f() {
            return jp.tokyodisneyresort.portalapp.di.modules.B0.c(e());
        }

        @Override // dagger.android.a
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void a(UseDateSelectActivity useDateSelectActivity) {
            d(useDateSelectActivity);
        }

        private J3(C2186a c2186a, N7 n9, UseDateSelectActivity useDateSelectActivity) {
            this.b = this;
            this.a = c2186a;
            b(n9, useDateSelectActivity);
        }
    }

    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class K implements jp.tokyodisneyresort.portalapp.di.modules.D1.a {
        private final C2186a a;
        private final C2276p0 b;

        @Override // dagger.android.a.InterfaceC0080a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public jp.tokyodisneyresort.portalapp.di.modules.D1 a(EntertainmentDetailFragment entertainmentDetailFragment) {
            g.b(entertainmentDetailFragment);
            return new L(this.a, this.b, entertainmentDetailFragment);
        }

        private K(C2186a c2186a, C2276p0 c2276p0) {
            this.a = c2186a;
            this.b = c2276p0;
        }
    }

    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class K0 implements InterfaceC1835v6 {
        private final C2186a a;
        private final K0 b;
        private h<androidx.lifecycle.I> c;
        private h<LoginActivity> d;
        private h e;
        private h<androidx.lifecycle.K.b> f;
        private h<LoginScreenStore> g;
        private h<t1> h;

        private void b(C1858y2 c1858y2, LoginActivity loginActivity) {
            this.c = p015f7.c.c(jp.tokyodisneyresort.portalapp.di.modules.B2.a(c1858y2, this.a.V));
            this.d = e.a(loginActivity);
            f fVarB = f.b(2).c(BaseScreenStore.class, this.a.W).c(LoginScreenStore.class, this.c).b();
            this.e = fVarB;
            jp.tokyodisneyresort.portalapp.di.modules.B0 b0A = jp.tokyodisneyresort.portalapp.di.modules.B0.a(fVarB);
            this.f = b0A;
            this.g = p015f7.c.c(jp.tokyodisneyresort.portalapp.di.modules.A2.a(c1858y2, this.d, b0A));
            this.h = p015f7.c.c(C1867z2.a(c1858y2));
        }

        /* JADX WARN: Multi-variable type inference failed */
        private LoginActivity d(LoginActivity loginActivity) {
            r0.m(loginActivity, f());
            r0.f(loginActivity, this.a.u1());
            r0.a(loginActivity, (d) this.a.V.get());
            r0.k(loginActivity, (NewsStoreWrapper) this.a.N0.get());
            r0.i(loginActivity, (x8.R2) this.a.Q0.get());
            r0.j(loginActivity, (q) this.a.R0.get());
            r0.d(loginActivity, (BaseFastPassStoreWrapper) this.a.S0.get());
            r0.b(loginActivity, (x8.d) this.a.e1.get());
            r0.c(loginActivity, (q) this.a.f1.get());
            r0.e(loginActivity, this.a.u1());
            r0.h(loginActivity, (LocationStoreWrapper) this.a.g1.get());
            r0.l(loginActivity, (UserStoreWrapper) this.a.h1.get());
            r0.g(loginActivity, (p069w7.U) this.a.k1.get());
            n9.J.d(loginActivity, (o4) this.a.P1.get());
            n9.J.e(loginActivity, (q) this.a.Q1.get());
            n9.J.a(loginActivity, (d) this.a.V.get());
            n9.J.c(loginActivity, this.g.get());
            n9.J.b(loginActivity, this.h.get());
            return loginActivity;
        }

        private Map<Class<? extends androidx.lifecycle.I>, b<androidx.lifecycle.I>> e() {
            return AbstractC1926u.n(BaseScreenStore.class, this.a.W, LoginScreenStore.class, this.c);
        }

        private androidx.lifecycle.K.b f() {
            return jp.tokyodisneyresort.portalapp.di.modules.B0.c(e());
        }

        @Override // dagger.android.a
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void a(LoginActivity loginActivity) {
            d(loginActivity);
        }

        private K0(C2186a c2186a, C1858y2 c1858y2, LoginActivity loginActivity) {
            this.b = this;
            this.a = c2186a;
            b(c1858y2, loginActivity);
        }
    }

    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class K1 implements Y6.a {
        private final C2186a a;

        @Override // dagger.android.a.InterfaceC0080a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Y6 a(PhotoKeyActivity photoKeyActivity) {
            g.b(photoKeyActivity);
            return new L1(this.a, new C1860y4(), photoKeyActivity);
        }

        private K1(C2186a c2186a) {
            this.a = c2186a;
        }
    }

    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class K2 implements InterfaceC1675d7 {
        private final C2186a a;
        private final K2 b;
        private h<androidx.lifecycle.I> c;
        private h<PurchaseHistoryActivity> d;
        private h e;
        private h<androidx.lifecycle.K.b> f;
        private h<PurchaseHistoryStore> g;

        private void b(P5 p9, PurchaseHistoryActivity purchaseHistoryActivity) {
            this.c = p015f7.c.c(R5.a(p9, this.a.V));
            this.d = e.a(purchaseHistoryActivity);
            f fVarB = f.b(2).c(BaseScreenStore.class, this.a.W).c(PurchaseHistoryStore.class, this.c).b();
            this.e = fVarB;
            jp.tokyodisneyresort.portalapp.di.modules.B0 b0A = jp.tokyodisneyresort.portalapp.di.modules.B0.a(fVarB);
            this.f = b0A;
            this.g = p015f7.c.c(Q5.a(p9, this.d, b0A));
        }

        /* JADX WARN: Multi-variable type inference failed */
        private PurchaseHistoryActivity d(PurchaseHistoryActivity purchaseHistoryActivity) {
            r0.m(purchaseHistoryActivity, f());
            r0.f(purchaseHistoryActivity, this.a.u1());
            r0.a(purchaseHistoryActivity, (d) this.a.V.get());
            r0.k(purchaseHistoryActivity, (NewsStoreWrapper) this.a.N0.get());
            r0.i(purchaseHistoryActivity, (x8.R2) this.a.Q0.get());
            r0.j(purchaseHistoryActivity, (q) this.a.R0.get());
            r0.d(purchaseHistoryActivity, (BaseFastPassStoreWrapper) this.a.S0.get());
            r0.b(purchaseHistoryActivity, (x8.d) this.a.e1.get());
            r0.c(purchaseHistoryActivity, (q) this.a.f1.get());
            r0.e(purchaseHistoryActivity, this.a.u1());
            r0.h(purchaseHistoryActivity, (LocationStoreWrapper) this.a.g1.get());
            r0.l(purchaseHistoryActivity, (UserStoreWrapper) this.a.h1.get());
            r0.g(purchaseHistoryActivity, (p069w7.U) this.a.k1.get());
            ka.o.b(purchaseHistoryActivity, (d) this.a.V.get());
            ka.o.c(purchaseHistoryActivity, this.g.get());
            ka.o.a(purchaseHistoryActivity, (x8.r3) this.a.u2.get());
            return purchaseHistoryActivity;
        }

        private Map<Class<? extends androidx.lifecycle.I>, b<androidx.lifecycle.I>> e() {
            return AbstractC1926u.n(BaseScreenStore.class, this.a.W, PurchaseHistoryStore.class, this.c);
        }

        private androidx.lifecycle.K.b f() {
            return jp.tokyodisneyresort.portalapp.di.modules.B0.c(e());
        }

        @Override // dagger.android.a
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void a(PurchaseHistoryActivity purchaseHistoryActivity) {
            d(purchaseHistoryActivity);
        }

        private K2(C2186a c2186a, P5 p9, PurchaseHistoryActivity purchaseHistoryActivity) {
            this.b = this;
            this.a = c2186a;
            b(p9, purchaseHistoryActivity);
        }
    }

    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class K3 implements InterfaceC1765n7.a {
        private final C2186a a;

        @Override // dagger.android.a.InterfaceC0080a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public InterfaceC1765n7 a(UserSettingsActivity userSettingsActivity) {
            g.b(userSettingsActivity);
            return new L3(this.a, new R7(), userSettingsActivity);
        }

        private K3(C2186a c2186a) {
            this.a = c2186a;
        }
    }

    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class L implements jp.tokyodisneyresort.portalapp.di.modules.D1 {
        private final C2186a a;
        private final C2276p0 b;
        private final L c;

        private EntertainmentDetailFragment c(EntertainmentDetailFragment entertainmentDetailFragment) {
            p012e7.c.a(entertainmentDetailFragment, this.b.g());
            u.a(entertainmentDetailFragment, (d) this.a.V.get());
            u.c(entertainmentDetailFragment, (FacilityDetailCommonScreenStore) this.b.n.get());
            u.b(entertainmentDetailFragment, (x8.W) this.b.o.get());
            return entertainmentDetailFragment;
        }

        @Override // dagger.android.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(EntertainmentDetailFragment entertainmentDetailFragment) {
            c(entertainmentDetailFragment);
        }

        private L(C2186a c2186a, C2276p0 c2276p0, EntertainmentDetailFragment entertainmentDetailFragment) {
            this.c = this;
            this.a = c2186a;
            this.b = c2276p0;
        }
    }

    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class L0 implements N6.a {
        private final C2186a a;

        @Override // dagger.android.a.InterfaceC0080a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public N6 a(LoginOneIDActivity loginOneIDActivity) {
            g.b(loginOneIDActivity);
            return new M0(this.a, loginOneIDActivity);
        }

        private L0(C2186a c2186a) {
            this.a = c2186a;
        }
    }

    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class L1 implements Y6 {
        private final C2186a a;
        private final L1 b;
        private h<androidx.lifecycle.I> c;
        private h<PhotoKeyActivity> d;
        private h e;
        private h<androidx.lifecycle.K.b> f;
        private h<PhotoKeyScreenStore> g;
        private h<f3> h;

        private void b(C1860y4 c1860y4, PhotoKeyActivity photoKeyActivity) {
            this.c = p015f7.c.c(B4.a(c1860y4, this.a.V));
            this.d = e.a(photoKeyActivity);
            f fVarB = f.b(2).c(BaseScreenStore.class, this.a.W).c(PhotoKeyScreenStore.class, this.c).b();
            this.e = fVarB;
            jp.tokyodisneyresort.portalapp.di.modules.B0 b0A = jp.tokyodisneyresort.portalapp.di.modules.B0.a(fVarB);
            this.f = b0A;
            this.g = p015f7.c.c(A4.a(c1860y4, this.d, b0A));
            this.h = p015f7.c.c(C1869z4.a(c1860y4, this.a.M0));
        }

        /* JADX WARN: Multi-variable type inference failed */
        private PhotoKeyActivity d(PhotoKeyActivity photoKeyActivity) {
            r0.m(photoKeyActivity, f());
            r0.f(photoKeyActivity, this.a.u1());
            r0.a(photoKeyActivity, (d) this.a.V.get());
            r0.k(photoKeyActivity, (NewsStoreWrapper) this.a.N0.get());
            r0.i(photoKeyActivity, (x8.R2) this.a.Q0.get());
            r0.j(photoKeyActivity, (q) this.a.R0.get());
            r0.d(photoKeyActivity, (BaseFastPassStoreWrapper) this.a.S0.get());
            r0.b(photoKeyActivity, (x8.d) this.a.e1.get());
            r0.c(photoKeyActivity, (q) this.a.f1.get());
            r0.e(photoKeyActivity, this.a.u1());
            r0.h(photoKeyActivity, (LocationStoreWrapper) this.a.g1.get());
            r0.l(photoKeyActivity, (UserStoreWrapper) this.a.h1.get());
            r0.g(photoKeyActivity, (p069w7.U) this.a.k1.get());
            da.f.c(photoKeyActivity, this.g.get());
            da.f.b(photoKeyActivity, (d) this.a.V.get());
            da.f.a(photoKeyActivity, this.h.get());
            return photoKeyActivity;
        }

        private Map<Class<? extends androidx.lifecycle.I>, b<androidx.lifecycle.I>> e() {
            return AbstractC1926u.n(BaseScreenStore.class, this.a.W, PhotoKeyScreenStore.class, this.c);
        }

        private androidx.lifecycle.K.b f() {
            return jp.tokyodisneyresort.portalapp.di.modules.B0.c(e());
        }

        @Override // dagger.android.a
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void a(PhotoKeyActivity photoKeyActivity) {
            d(photoKeyActivity);
        }

        private L1(C2186a c2186a, C1860y4 c1860y4, PhotoKeyActivity photoKeyActivity) {
            this.b = this;
            this.a = c2186a;
            b(c1860y4, photoKeyActivity);
        }
    }

    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class L2 implements InterfaceC1684e7.a {
        private final C2186a a;

        @Override // dagger.android.a.InterfaceC0080a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public InterfaceC1684e7 a(PushLoadingActivity pushLoadingActivity) {
            g.b(pushLoadingActivity);
            return new M2(this.a, new S5(), pushLoadingActivity);
        }

        private L2(C2186a c2186a) {
            this.a = c2186a;
        }
    }

    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class L3 implements InterfaceC1765n7 {
        private final C2186a a;
        private final L3 b;
        private h<androidx.lifecycle.I> c;
        private h<UserSettingsActivity> d;
        private h e;
        private h<androidx.lifecycle.K.b> f;
        private h<UserSettingsScreenStore> g;
        private h<p4> h;

        private void b(R7 r9, UserSettingsActivity userSettingsActivity) {
            this.c = p015f7.c.c(U7.a(r9, this.a.V));
            this.d = e.a(userSettingsActivity);
            f fVarB = f.b(2).c(BaseScreenStore.class, this.a.W).c(UserSettingsScreenStore.class, this.c).b();
            this.e = fVarB;
            jp.tokyodisneyresort.portalapp.di.modules.B0 b0A = jp.tokyodisneyresort.portalapp.di.modules.B0.a(fVarB);
            this.f = b0A;
            this.g = p015f7.c.c(T7.a(r9, this.d, b0A));
            this.h = p015f7.c.c(S7.a(r9, this.a.P0));
        }

        /* JADX WARN: Multi-variable type inference failed */
        private UserSettingsActivity d(UserSettingsActivity userSettingsActivity) {
            r0.m(userSettingsActivity, f());
            r0.f(userSettingsActivity, this.a.u1());
            r0.a(userSettingsActivity, (d) this.a.V.get());
            r0.k(userSettingsActivity, (NewsStoreWrapper) this.a.N0.get());
            r0.i(userSettingsActivity, (x8.R2) this.a.Q0.get());
            r0.j(userSettingsActivity, (q) this.a.R0.get());
            r0.d(userSettingsActivity, (BaseFastPassStoreWrapper) this.a.S0.get());
            r0.b(userSettingsActivity, (x8.d) this.a.e1.get());
            r0.c(userSettingsActivity, (q) this.a.f1.get());
            r0.e(userSettingsActivity, this.a.u1());
            r0.h(userSettingsActivity, (LocationStoreWrapper) this.a.g1.get());
            r0.l(userSettingsActivity, (UserStoreWrapper) this.a.h1.get());
            r0.g(userSettingsActivity, (p069w7.U) this.a.k1.get());
            a0.d(userSettingsActivity, this.g.get());
            a0.a(userSettingsActivity, this.h.get());
            a0.c(userSettingsActivity, (d) this.a.V.get());
            a0.e(userSettingsActivity, (o4) this.a.P1.get());
            a0.b(userSettingsActivity, (q) this.a.Q1.get());
            return userSettingsActivity;
        }

        private Map<Class<? extends androidx.lifecycle.I>, b<androidx.lifecycle.I>> e() {
            return AbstractC1926u.n(BaseScreenStore.class, this.a.W, UserSettingsScreenStore.class, this.c);
        }

        private androidx.lifecycle.K.b f() {
            return jp.tokyodisneyresort.portalapp.di.modules.B0.c(e());
        }

        @Override // dagger.android.a
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void a(UserSettingsActivity userSettingsActivity) {
            d(userSettingsActivity);
        }

        private L3(C2186a c2186a, R7 r9, UserSettingsActivity userSettingsActivity) {
            this.b = this;
            this.a = c2186a;
            b(r9, userSettingsActivity);
        }
    }

    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class M implements E6.a {
        private final C2186a a;

        @Override // dagger.android.a.InterfaceC0080a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public E6 a(EntryRequestActivity entryRequestActivity) {
            g.b(entryRequestActivity);
            return new N(this.a, new C1714i1(), entryRequestActivity);
        }

        private M(C2186a c2186a) {
            this.a = c2186a;
        }
    }

    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class M0 implements N6 {
        private final C2186a a;
        private final M0 b;

        /* JADX WARN: Multi-variable type inference failed */
        private LoginOneIDActivity c(LoginOneIDActivity loginOneIDActivity) {
            r0.m(loginOneIDActivity, this.a.L1());
            r0.f(loginOneIDActivity, this.a.u1());
            r0.a(loginOneIDActivity, (d) this.a.V.get());
            r0.k(loginOneIDActivity, (NewsStoreWrapper) this.a.N0.get());
            r0.i(loginOneIDActivity, (x8.R2) this.a.Q0.get());
            r0.j(loginOneIDActivity, (q) this.a.R0.get());
            r0.d(loginOneIDActivity, (BaseFastPassStoreWrapper) this.a.S0.get());
            r0.b(loginOneIDActivity, (x8.d) this.a.e1.get());
            r0.c(loginOneIDActivity, (q) this.a.f1.get());
            r0.e(loginOneIDActivity, this.a.u1());
            r0.h(loginOneIDActivity, (LocationStoreWrapper) this.a.g1.get());
            r0.l(loginOneIDActivity, (UserStoreWrapper) this.a.h1.get());
            r0.g(loginOneIDActivity, (p069w7.U) this.a.k1.get());
            t0.a(loginOneIDActivity, (o4) this.a.P1.get());
            t0.b(loginOneIDActivity, (q) this.a.Q1.get());
            return loginOneIDActivity;
        }

        @Override // dagger.android.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(LoginOneIDActivity loginOneIDActivity) {
            c(loginOneIDActivity);
        }

        private M0(C2186a c2186a, LoginOneIDActivity loginOneIDActivity) {
            this.b = this;
            this.a = c2186a;
        }
    }

    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class M1 implements T4.a {
        private final C2186a a;
        private final J1 b;

        @Override // dagger.android.a.InterfaceC0080a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public T4 a(PhotoListFragment photoListFragment) {
            g.b(photoListFragment);
            return new N1(this.a, this.b, photoListFragment);
        }

        private M1(C2186a c2186a, J1 j1) {
            this.a = c2186a;
            this.b = j1;
        }
    }

    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class M2 implements InterfaceC1684e7 {
        private final C2186a a;
        private final M2 b;
        private h<androidx.lifecycle.I> c;
        private h<PushLoadingActivity> d;
        private h e;
        private h<androidx.lifecycle.K.b> f;
        private h<PushLoadingScreenStore> g;
        private h<x8.t3> h;

        private void b(S5 s9, PushLoadingActivity pushLoadingActivity) {
            this.c = p015f7.c.c(V5.a(s9, this.a.V));
            this.d = e.a(pushLoadingActivity);
            f fVarB = f.b(2).c(BaseScreenStore.class, this.a.W).c(PushLoadingScreenStore.class, this.c).b();
            this.e = fVarB;
            jp.tokyodisneyresort.portalapp.di.modules.B0 b0A = jp.tokyodisneyresort.portalapp.di.modules.B0.a(fVarB);
            this.f = b0A;
            this.g = p015f7.c.c(U5.a(s9, this.d, b0A));
            this.h = p015f7.c.c(T5.a(s9, this.a.i0, this.a.s0));
        }

        /* JADX WARN: Multi-variable type inference failed */
        private PushLoadingActivity d(PushLoadingActivity pushLoadingActivity) {
            r0.m(pushLoadingActivity, f());
            r0.f(pushLoadingActivity, this.a.u1());
            r0.a(pushLoadingActivity, (d) this.a.V.get());
            r0.k(pushLoadingActivity, (NewsStoreWrapper) this.a.N0.get());
            r0.i(pushLoadingActivity, (x8.R2) this.a.Q0.get());
            r0.j(pushLoadingActivity, (q) this.a.R0.get());
            r0.d(pushLoadingActivity, (BaseFastPassStoreWrapper) this.a.S0.get());
            r0.b(pushLoadingActivity, (x8.d) this.a.e1.get());
            r0.c(pushLoadingActivity, (q) this.a.f1.get());
            r0.e(pushLoadingActivity, this.a.u1());
            r0.h(pushLoadingActivity, (LocationStoreWrapper) this.a.g1.get());
            r0.l(pushLoadingActivity, (UserStoreWrapper) this.a.h1.get());
            r0.g(pushLoadingActivity, (p069w7.U) this.a.k1.get());
            g9.f.a(pushLoadingActivity, (d) this.a.V.get());
            g9.f.c(pushLoadingActivity, this.g.get());
            g9.f.b(pushLoadingActivity, this.h.get());
            return pushLoadingActivity;
        }

        private Map<Class<? extends androidx.lifecycle.I>, b<androidx.lifecycle.I>> e() {
            return AbstractC1926u.n(BaseScreenStore.class, this.a.W, PushLoadingScreenStore.class, this.c);
        }

        private androidx.lifecycle.K.b f() {
            return jp.tokyodisneyresort.portalapp.di.modules.B0.c(e());
        }

        @Override // dagger.android.a
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void a(PushLoadingActivity pushLoadingActivity) {
            d(pushLoadingActivity);
        }

        private M2(C2186a c2186a, S5 s9, PushLoadingActivity pushLoadingActivity) {
            this.b = this;
            this.a = c2186a;
            b(s9, pushLoadingActivity);
        }
    }

    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class M3 implements p {
        private final C2186a a;
        private final M3 b;
        private h<WinningEntryRequestDetailStoreWrapper> c;
        private h<r4> d;
        private h<q<D8.Q>> e;

        private void b(V7 v9) {
            this.c = p015f7.c.c(Y7.a(v9));
            this.d = p015f7.c.c(W7.a(v9, this.a.z1));
            this.e = p015f7.c.c(X7.a(v9, this.c));
        }

        /* JADX WARN: Multi-variable type inference failed */
        private WinningEntryRequestDetailActivity c(WinningEntryRequestDetailActivity winningEntryRequestDetailActivity) {
            r0.m(winningEntryRequestDetailActivity, this.a.L1());
            r0.f(winningEntryRequestDetailActivity, this.a.u1());
            r0.a(winningEntryRequestDetailActivity, (d) this.a.V.get());
            r0.k(winningEntryRequestDetailActivity, (NewsStoreWrapper) this.a.N0.get());
            r0.i(winningEntryRequestDetailActivity, (x8.R2) this.a.Q0.get());
            r0.j(winningEntryRequestDetailActivity, (q) this.a.R0.get());
            r0.d(winningEntryRequestDetailActivity, (BaseFastPassStoreWrapper) this.a.S0.get());
            r0.b(winningEntryRequestDetailActivity, (x8.d) this.a.e1.get());
            r0.c(winningEntryRequestDetailActivity, (q) this.a.f1.get());
            r0.e(winningEntryRequestDetailActivity, this.a.u1());
            r0.h(winningEntryRequestDetailActivity, (LocationStoreWrapper) this.a.g1.get());
            r0.l(winningEntryRequestDetailActivity, (UserStoreWrapper) this.a.h1.get());
            r0.g(winningEntryRequestDetailActivity, (p069w7.U) this.a.k1.get());
            k.c(winningEntryRequestDetailActivity, this.c.get());
            k.a(winningEntryRequestDetailActivity, this.d.get());
            k.b(winningEntryRequestDetailActivity, this.e.get());
            return winningEntryRequestDetailActivity;
        }

        @Override // p077y7.p
        public void a(WinningEntryRequestDetailActivity winningEntryRequestDetailActivity) {
            c(winningEntryRequestDetailActivity);
        }

        private M3(C2186a c2186a, V7 v9) {
            this.b = this;
            this.a = c2186a;
            b(v9);
        }
    }

    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class N implements E6 {
        private final C2186a a;
        private final N b;
        private p015f7.h<InterfaceC1777p1.a> c;
        private p015f7.h<InterfaceC1759n1.a> d;
        private p015f7.h<InterfaceC1741l1.a> e;
        private p015f7.h<InterfaceC1786q1.a> f;
        private p015f7.h<InterfaceC1750m1.a> g;
        private p015f7.h<InterfaceC1723j1.a> h;
        private p015f7.h<InterfaceC1768o1.a> i;
        private p015f7.h<InterfaceC1732k1.a> j;
        private p015f7.h<c8.e> k;
        private p015f7.h<x8.P> l;
        private p015f7.h<EntryRequestActivity> m;
        private p015f7.h<E8.a> n;
        private p015f7.h<EntryRequestScreenStore> o;

        /* JADX INFO: compiled from: DaggerApplicationComponent.java */
        class a implements p015f7.h<InterfaceC1777p1.a> {
            a() {
            }

            @Override // p042o7.b
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public InterfaceC1777p1.a get() {
                return new C2213c0(N.this.a, N.this.b);
            }
        }

        /* JADX INFO: compiled from: DaggerApplicationComponent.java */
        class b implements p015f7.h<InterfaceC1759n1.a> {
            b() {
            }

            @Override // p042o7.b
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public InterfaceC1759n1.a get() {
                return new Y(N.this.a, N.this.b);
            }
        }

        /* JADX INFO: renamed from: y7.c$N$c, reason: collision with other inner class name */
        /* JADX INFO: compiled from: DaggerApplicationComponent.java */
        class C0127c implements p015f7.h<InterfaceC1741l1.a> {
            C0127c() {
            }

            @Override // p042o7.b
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public InterfaceC1741l1.a get() {
                return new S(N.this.a, N.this.b);
            }
        }

        /* JADX INFO: compiled from: DaggerApplicationComponent.java */
        class d implements p015f7.h<InterfaceC1786q1.a> {
            d() {
            }

            @Override // p042o7.b
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public InterfaceC1786q1.a get() {
                return new C2223e0(N.this.a, N.this.b);
            }
        }

        /* JADX INFO: compiled from: DaggerApplicationComponent.java */
        class e implements p015f7.h<InterfaceC1750m1.a> {
            e() {
            }

            @Override // p042o7.b
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public InterfaceC1750m1.a get() {
                return new W(N.this.a, N.this.b);
            }
        }

        /* JADX INFO: compiled from: DaggerApplicationComponent.java */
        class f implements p015f7.h<InterfaceC1723j1.a> {
            f() {
            }

            @Override // p042o7.b
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public InterfaceC1723j1.a get() {
                return new O(N.this.a, N.this.b);
            }
        }

        /* JADX INFO: compiled from: DaggerApplicationComponent.java */
        class g implements p015f7.h<InterfaceC1768o1.a> {
            g() {
            }

            @Override // p042o7.b
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public InterfaceC1768o1.a get() {
                return new C2204a0(N.this.a, N.this.b);
            }
        }

        /* JADX INFO: compiled from: DaggerApplicationComponent.java */
        class h implements p015f7.h<InterfaceC1732k1.a> {
            h() {
            }

            @Override // p042o7.b
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public InterfaceC1732k1.a get() {
                return new Q(N.this.a, N.this.b);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public DispatchingAndroidInjector<Object> g() {
            return dagger.android.b.a(k(), AbstractC1926u.l());
        }

        private void h(C1714i1 c1714i1, EntryRequestActivity entryRequestActivity) {
            this.c = new a();
            this.d = new b();
            this.e = new C0127c();
            this.f = new d();
            this.g = new e();
            this.h = new f();
            this.i = new g();
            this.j = new h();
            this.k = c8.f.a(this.a.D1, this.a.z1, this.a.Z0, this.a.I0, this.a.d1, this.a.D0);
            this.l = p015f7.c.c(C1794r1.a(c1714i1, this.a.I1, this.a.z1, this.a.I0, this.k));
            p015f7.d dVarA = p015f7.e.a(entryRequestActivity);
            this.m = dVarA;
            p015f7.h<E8.a> hVarC = p015f7.c.c(C1812t1.a(c1714i1, dVarA, this.a.V));
            this.n = hVarC;
            this.o = p015f7.c.c(C1803s1.a(c1714i1, this.m, hVarC));
        }

        /* JADX WARN: Multi-variable type inference failed */
        private EntryRequestActivity j(EntryRequestActivity entryRequestActivity) {
            r0.m(entryRequestActivity, this.a.L1());
            r0.f(entryRequestActivity, this.a.u1());
            r0.a(entryRequestActivity, (w8.d) this.a.V.get());
            r0.k(entryRequestActivity, (NewsStoreWrapper) this.a.N0.get());
            r0.i(entryRequestActivity, (x8.R2) this.a.Q0.get());
            r0.j(entryRequestActivity, (q) this.a.R0.get());
            r0.d(entryRequestActivity, (BaseFastPassStoreWrapper) this.a.S0.get());
            r0.b(entryRequestActivity, (x8.d) this.a.e1.get());
            r0.c(entryRequestActivity, (q) this.a.f1.get());
            r0.e(entryRequestActivity, this.a.u1());
            r0.h(entryRequestActivity, (LocationStoreWrapper) this.a.g1.get());
            r0.l(entryRequestActivity, (UserStoreWrapper) this.a.h1.get());
            r0.g(entryRequestActivity, (p069w7.U) this.a.k1.get());
            j.b(entryRequestActivity, g());
            j.c(entryRequestActivity, (w8.d) this.a.V.get());
            j.a(entryRequestActivity, this.l.get());
            j.d(entryRequestActivity, this.n.get());
            return entryRequestActivity;
        }

        private Map<Class<?>, p042o7.b<dagger.android.a.InterfaceC0080a<?>>> k() {
            return AbstractC1926u.b(53).f(DebugSettingsActivity.class, this.a.c).f(MainActivity.class, this.a.d).f(LoginActivity.class, this.a.e).f(LoginOneIDActivity.class, this.a.f).f(AvatarSelectActivity.class, this.a.g).f(TicketDetailActivity.class, this.a.h).f(ParkInformationActivity.class, this.a.i).f(NewsListActivity.class, this.a.j).f(PhotoKeyActivity.class, this.a.k).f(PhotoActivity.class, this.a.l).f(PhotoMapActivity.class, this.a.m).f(TicketQRScanActivity.class, this.a.n).f(EntryRequestActivity.class, this.a.o).f(EntryRequestInfoActivity.class, this.a.p).f(RefactoredFastPassActivity.class, this.a.q).f(PriorityPassActivity.class, this.a.r).f(OnlineCheckInActivity.class, this.a.s).f(PushLoadingActivity.class, this.a.t).f(DetailActivity.class, this.a.u).f(DetailMapActivity.class, this.a.v).f(FacilityDetailActivity.class, this.a.w).f(ExperienceShareActivity.class, this.a.x).f(FutureMultiAssignActivity.class, this.a.y).f(TpsTicketSelectActivity.class, this.a.z).f(NicknameChangeActivity.class, this.a.A).f(NewsDetailActivity.class, this.a.B).f(TpsWebViewActivity.class, this.a.C).f(Tvc2WebViewActivity.class, this.a.D).f(UserSettingsActivity.class, this.a.E).f(M8.b.class, this.a.F).f(PurchaseHistoryActivity.class, this.a.G).f(PremierAccessActivity.class, this.a.H).f(RecommendFoodsDetailActivity.class, this.a.I).f(MobileOrderWebViewActivity.class, this.a.J).f(MobileOrderConflictActivity.class, this.a.K).f(MobileOrderTicketSelectActivity.class, this.a.L).f(MessageDetailActivity.class, this.a.M).f(MessageListActivity.class, this.a.N).f(FunderfulQRScanActivity.class, this.a.O).f(SpotLightDetailActivity.class, this.a.P).f(UseDateSelectActivity.class, this.a.Q).f(NotificationSettingsActivity.class, this.a.R).f(BrazeRoutingActivity.class, this.a.S).f(GoodsBarcodeScanActivity.class, this.a.T).f(JoinGroupIdActivity.class, this.a.U).f(EntryRequestTicketSelectFragment.class, this.c).f(EntryRequestSelectFragment.class, this.d).f(EntryRequestDetailFragment.class, this.e).f(EntryRequestTimeSelectFragment.class, this.f).f(EntryRequestPreConfirmFragment.class, this.g).f(EntryRequestConfirmFragment.class, this.h).f(EntryRequestTicketConfirmFragment.class, this.i).f(EntryRequestConflictFragment.class, this.j).a();
        }

        @Override // dagger.android.a
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public void a(EntryRequestActivity entryRequestActivity) {
            j(entryRequestActivity);
        }

        private N(C2186a c2186a, C1714i1 c1714i1, EntryRequestActivity entryRequestActivity) {
            this.b = this;
            this.a = c2186a;
            h(c1714i1, entryRequestActivity);
        }
    }

    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class N0 implements InterfaceC1844w6.a {
        private final C2186a a;

        @Override // dagger.android.a.InterfaceC0080a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public InterfaceC1844w6 a(MainActivity mainActivity) {
            g.b(mainActivity);
            return new O0(this.a, new p081z7.e(), mainActivity);
        }

        private N0(C2186a c2186a) {
            this.a = c2186a;
        }
    }

    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class N1 implements T4 {
        private final C2186a a;
        private final J1 b;
        private final N1 c;

        /* JADX WARN: Multi-variable type inference failed */
        private PhotoListFragment c(PhotoListFragment photoListFragment) {
            p012e7.c.a(photoListFragment, this.b.g());
            S9.N0.a(photoListFragment, (d) this.a.V.get());
            S9.N0.e(photoListFragment, (PhotoScreenStore) this.b.t.get());
            S9.N0.d(photoListFragment, (h3) this.b.u.get());
            S9.N0.b(photoListFragment, (p069w7.U) this.a.k1.get());
            S9.N0.c(photoListFragment, (LocationStoreWrapper) this.a.g1.get());
            return photoListFragment;
        }

        @Override // dagger.android.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(PhotoListFragment photoListFragment) {
            c(photoListFragment);
        }

        private N1(C2186a c2186a, J1 j1, PhotoListFragment photoListFragment) {
            this.c = this;
            this.a = c2186a;
            this.b = j1;
        }
    }

    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class N2 implements InterfaceC1693f7.a {
        private final C2186a a;

        @Override // dagger.android.a.InterfaceC0080a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public InterfaceC1693f7 a(RecommendFoodsDetailActivity recommendFoodsDetailActivity) {
            g.b(recommendFoodsDetailActivity);
            return new O2(this.a, new W5(), recommendFoodsDetailActivity);
        }

        private N2(C2186a c2186a) {
            this.a = c2186a;
        }
    }

    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class O implements InterfaceC1723j1.a {
        private final C2186a a;
        private final N b;

        @Override // dagger.android.a.InterfaceC0080a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public InterfaceC1723j1 a(EntryRequestConfirmFragment entryRequestConfirmFragment) {
            g.b(entryRequestConfirmFragment);
            return new P(this.a, this.b, new C1642a1(), entryRequestConfirmFragment);
        }

        private O(C2186a c2186a, N n) {
            this.a = c2186a;
            this.b = n;
        }
    }

    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class O0 implements InterfaceC1844w6 {
        private final C2186a a;
        private final O0 b;
        private h<androidx.lifecycle.I> c;
        private h<z7.f.a> d;
        private h<z7.g.a> e;
        private h<MainActivity> f;
        private h g;
        private h<androidx.lifecycle.K.b> h;
        private h<MainScreenStore> i;
        private h<x8.G1> j;

        /* JADX INFO: compiled from: DaggerApplicationComponent.java */
        class a implements h<z7.f.a> {
            a() {
            }

            @Override // p042o7.b
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public z7.f.a get() {
                return new H0(O0.this.a, O0.this.b);
            }
        }

        /* JADX INFO: compiled from: DaggerApplicationComponent.java */
        class b implements h<z7.g.a> {
            b() {
            }

            @Override // p042o7.b
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public z7.g.a get() {
                return new C3(O0.this.a, O0.this.b);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public DispatchingAndroidInjector<Object> g() {
            return dagger.android.b.a(k(), AbstractC1926u.l());
        }

        private void h(p081z7.e eVar, MainActivity mainActivity) {
            this.c = p015f7.c.c(p081z7.j.a(eVar, this.a.V));
            this.d = new a();
            this.e = new b();
            this.f = e.a(mainActivity);
            f fVarB = f.b(2).c(BaseScreenStore.class, this.a.W).c(MainScreenStore.class, this.c).b();
            this.g = fVarB;
            jp.tokyodisneyresort.portalapp.di.modules.B0 b0A = jp.tokyodisneyresort.portalapp.di.modules.B0.a(fVarB);
            this.h = b0A;
            this.i = p015f7.c.c(i.a(eVar, this.f, b0A));
            this.j = p015f7.c.c(p081z7.h.a(eVar, this.a.S1, this.a.D1, this.a.s0, this.a.z1, this.a.k1, this.a.Z0, this.a.M0, this.a.x0, this.a.I0, this.a.D0, this.a.v0, this.a.V1, this.a.B1));
        }

        /* JADX WARN: Multi-variable type inference failed */
        private MainActivity j(MainActivity mainActivity) {
            r0.m(mainActivity, m());
            r0.f(mainActivity, this.a.u1());
            r0.a(mainActivity, (d) this.a.V.get());
            r0.k(mainActivity, (NewsStoreWrapper) this.a.N0.get());
            r0.i(mainActivity, (x8.R2) this.a.Q0.get());
            r0.j(mainActivity, (q) this.a.R0.get());
            r0.d(mainActivity, (BaseFastPassStoreWrapper) this.a.S0.get());
            r0.b(mainActivity, (x8.d) this.a.e1.get());
            r0.c(mainActivity, (q) this.a.f1.get());
            r0.e(mainActivity, this.a.u1());
            r0.h(mainActivity, (LocationStoreWrapper) this.a.g1.get());
            r0.l(mainActivity, (UserStoreWrapper) this.a.h1.get());
            r0.g(mainActivity, (p069w7.U) this.a.k1.get());
            j0.a(mainActivity, g());
            j0.c(mainActivity, (s1) this.a.s1.get());
            j0.d(mainActivity, (q) this.a.t1.get());
            j0.b(mainActivity, (d) this.a.V.get());
            j0.f(mainActivity, this.i.get());
            j0.e(mainActivity, this.j.get());
            return mainActivity;
        }

        private Map<Class<?>, p042o7.b<dagger.android.a.InterfaceC0080a<?>>> k() {
            return AbstractC1926u.b(47).f(DebugSettingsActivity.class, this.a.c).f(MainActivity.class, this.a.d).f(LoginActivity.class, this.a.e).f(LoginOneIDActivity.class, this.a.f).f(AvatarSelectActivity.class, this.a.g).f(TicketDetailActivity.class, this.a.h).f(ParkInformationActivity.class, this.a.i).f(NewsListActivity.class, this.a.j).f(PhotoKeyActivity.class, this.a.k).f(PhotoActivity.class, this.a.l).f(PhotoMapActivity.class, this.a.m).f(TicketQRScanActivity.class, this.a.n).f(EntryRequestActivity.class, this.a.o).f(EntryRequestInfoActivity.class, this.a.p).f(RefactoredFastPassActivity.class, this.a.q).f(PriorityPassActivity.class, this.a.r).f(OnlineCheckInActivity.class, this.a.s).f(PushLoadingActivity.class, this.a.t).f(DetailActivity.class, this.a.u).f(DetailMapActivity.class, this.a.v).f(FacilityDetailActivity.class, this.a.w).f(ExperienceShareActivity.class, this.a.x).f(FutureMultiAssignActivity.class, this.a.y).f(TpsTicketSelectActivity.class, this.a.z).f(NicknameChangeActivity.class, this.a.A).f(NewsDetailActivity.class, this.a.B).f(TpsWebViewActivity.class, this.a.C).f(Tvc2WebViewActivity.class, this.a.D).f(UserSettingsActivity.class, this.a.E).f(M8.b.class, this.a.F).f(PurchaseHistoryActivity.class, this.a.G).f(PremierAccessActivity.class, this.a.H).f(RecommendFoodsDetailActivity.class, this.a.I).f(MobileOrderWebViewActivity.class, this.a.J).f(MobileOrderConflictActivity.class, this.a.K).f(MobileOrderTicketSelectActivity.class, this.a.L).f(MessageDetailActivity.class, this.a.M).f(MessageListActivity.class, this.a.N).f(FunderfulQRScanActivity.class, this.a.O).f(SpotLightDetailActivity.class, this.a.P).f(UseDateSelectActivity.class, this.a.Q).f(NotificationSettingsActivity.class, this.a.R).f(BrazeRoutingActivity.class, this.a.S).f(GoodsBarcodeScanActivity.class, this.a.T).f(JoinGroupIdActivity.class, this.a.U).f(r9.O.class, this.d).f(w9.c.class, this.e).a();
        }

        private Map<Class<? extends androidx.lifecycle.I>, p042o7.b<androidx.lifecycle.I>> l() {
            return AbstractC1926u.n(BaseScreenStore.class, this.a.W, MainScreenStore.class, this.c);
        }

        private androidx.lifecycle.K.b m() {
            return jp.tokyodisneyresort.portalapp.di.modules.B0.c(l());
        }

        @Override // dagger.android.a
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public void a(MainActivity mainActivity) {
            j(mainActivity);
        }

        private O0(C2186a c2186a, p081z7.e eVar, MainActivity mainActivity) {
            this.b = this;
            this.a = c2186a;
            h(eVar, mainActivity);
        }
    }

    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class O1 implements Z6.a {
        private final C2186a a;

        @Override // dagger.android.a.InterfaceC0080a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Z6 a(PhotoMapActivity photoMapActivity) {
            g.b(photoMapActivity);
            return new P1(this.a, new C4(), photoMapActivity);
        }

        private O1(C2186a c2186a) {
            this.a = c2186a;
        }
    }

    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class O2 implements InterfaceC1693f7 {
        private final C2186a a;
        private final O2 b;
        private h<androidx.lifecycle.I> c;
        private h<RecommendFoodsDetailActivity> d;
        private h e;
        private h<androidx.lifecycle.K.b> f;
        private h<RecommendFoodsDetailScreenStore> g;
        private h<x8.u3> h;

        private void b(W5 w8, RecommendFoodsDetailActivity recommendFoodsDetailActivity) {
            this.c = p015f7.c.c(Z5.a(w8, this.a.V));
            this.d = e.a(recommendFoodsDetailActivity);
            f fVarB = f.b(2).c(BaseScreenStore.class, this.a.W).c(RecommendFoodsDetailScreenStore.class, this.c).b();
            this.e = fVarB;
            jp.tokyodisneyresort.portalapp.di.modules.B0 b0A = jp.tokyodisneyresort.portalapp.di.modules.B0.a(fVarB);
            this.f = b0A;
            this.g = p015f7.c.c(Y5.a(w8, this.d, b0A));
            this.h = p015f7.c.c(X5.a(w8, this.a.z0, this.a.I0));
        }

        /* JADX WARN: Multi-variable type inference failed */
        private RecommendFoodsDetailActivity d(RecommendFoodsDetailActivity recommendFoodsDetailActivity) {
            r0.m(recommendFoodsDetailActivity, f());
            r0.f(recommendFoodsDetailActivity, this.a.u1());
            r0.a(recommendFoodsDetailActivity, (d) this.a.V.get());
            r0.k(recommendFoodsDetailActivity, (NewsStoreWrapper) this.a.N0.get());
            r0.i(recommendFoodsDetailActivity, (x8.R2) this.a.Q0.get());
            r0.j(recommendFoodsDetailActivity, (q) this.a.R0.get());
            r0.d(recommendFoodsDetailActivity, (BaseFastPassStoreWrapper) this.a.S0.get());
            r0.b(recommendFoodsDetailActivity, (x8.d) this.a.e1.get());
            r0.c(recommendFoodsDetailActivity, (q) this.a.f1.get());
            r0.e(recommendFoodsDetailActivity, this.a.u1());
            r0.h(recommendFoodsDetailActivity, (LocationStoreWrapper) this.a.g1.get());
            r0.l(recommendFoodsDetailActivity, (UserStoreWrapper) this.a.h1.get());
            r0.g(recommendFoodsDetailActivity, (p069w7.U) this.a.k1.get());
            p.b(recommendFoodsDetailActivity, (d) this.a.V.get());
            p.c(recommendFoodsDetailActivity, this.g.get());
            p.a(recommendFoodsDetailActivity, this.h.get());
            p.d(recommendFoodsDetailActivity, (o4) this.a.P1.get());
            p.e(recommendFoodsDetailActivity, (q) this.a.Q1.get());
            return recommendFoodsDetailActivity;
        }

        private Map<Class<? extends androidx.lifecycle.I>, b<androidx.lifecycle.I>> e() {
            return AbstractC1926u.n(BaseScreenStore.class, this.a.W, RecommendFoodsDetailScreenStore.class, this.c);
        }

        private androidx.lifecycle.K.b f() {
            return jp.tokyodisneyresort.portalapp.di.modules.B0.c(e());
        }

        @Override // dagger.android.a
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void a(RecommendFoodsDetailActivity recommendFoodsDetailActivity) {
            d(recommendFoodsDetailActivity);
        }

        private O2(C2186a c2186a, W5 w8, RecommendFoodsDetailActivity recommendFoodsDetailActivity) {
            this.b = this;
            this.a = c2186a;
            b(w8, recommendFoodsDetailActivity);
        }
    }

    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class P implements InterfaceC1723j1 {
        private final C2186a a;
        private final N b;
        private final P c;
        private h<EntryRequestConfirmFragment> d;
        private h<EntryRequestConfirmScreenStore> e;
        private h<x8.H> f;

        private void b(C1642a1 c1642a1, EntryRequestConfirmFragment entryRequestConfirmFragment) {
            p015f7.d dVarA = e.a(entryRequestConfirmFragment);
            this.d = dVarA;
            this.e = p015f7.c.c(C1651b1.a(c1642a1, dVarA, this.a.o2));
            this.f = p015f7.c.c(x8.L.a(this.a.Z0, this.a.I1, this.a.z1, this.a.Y1));
        }

        /* JADX WARN: Multi-variable type inference failed */
        private EntryRequestConfirmFragment d(EntryRequestConfirmFragment entryRequestConfirmFragment) {
            p012e7.c.a(entryRequestConfirmFragment, this.b.g());
            W8.E.b(entryRequestConfirmFragment, (d) this.a.V.get());
            W8.E.e(entryRequestConfirmFragment, (EntryRequestScreenStore) this.b.o.get());
            W8.E.d(entryRequestConfirmFragment, (x8.P) this.b.l.get());
            W8.E.f(entryRequestConfirmFragment, this.e.get());
            W8.E.a(entryRequestConfirmFragment, this.f.get());
            W8.E.c(entryRequestConfirmFragment, (p069w7.U) this.a.k1.get());
            return entryRequestConfirmFragment;
        }

        @Override // dagger.android.a
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void a(EntryRequestConfirmFragment entryRequestConfirmFragment) {
            d(entryRequestConfirmFragment);
        }

        private P(C2186a c2186a, N n, C1642a1 c1642a1, EntryRequestConfirmFragment entryRequestConfirmFragment) {
            this.c = this;
            this.a = c2186a;
            this.b = n;
            b(c1642a1, entryRequestConfirmFragment);
        }
    }

    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class P0 implements k {
        private final C2186a a;
        private final P0 b;
        private h<MainMapStoreWrapper> c;
        private h<x8.F1> d;
        private h<q<w>> e;
        private h<jp.tokyodisneyresort.portalapp.ui.main.b> f;
        private h<androidx.lifecycle.I> g;
        private h<androidx.lifecycle.I> h;
        private h<androidx.lifecycle.I> i;
        private h<androidx.lifecycle.I> j;
        private h k;
        private h<androidx.lifecycle.K.b> l;
        private h<PlayTabScreenStore> m;
        private h<l3> n;
        private h<v9.A> o;
        private h<v9.q> p;
        private h<EatTabScreenStore> q;
        private h<x8.E> r;
        private h<q9.H> s;
        private h<q9.q> t;
        private h<BuyTabScreenStore> u;
        private h<x8.p> v;
        private h<p9.F> w;
        private h<p9.u> x;

        private void b(jp.tokyodisneyresort.portalapp.di.modules.C2 c2) {
            this.c = p015f7.c.c(jp.tokyodisneyresort.portalapp.di.modules.O2.a(c2));
            this.d = p015f7.c.c(jp.tokyodisneyresort.portalapp.di.modules.M2.a(c2, this.a.I0, this.a.l2, this.a.r1));
            this.e = p015f7.c.c(jp.tokyodisneyresort.portalapp.di.modules.D2.a(c2, this.c));
            this.f = p015f7.c.c(jp.tokyodisneyresort.portalapp.di.modules.N2.a(c2));
            this.g = p015f7.c.c(jp.tokyodisneyresort.portalapp.di.modules.T2.a(c2, this.a.V));
            this.h = p015f7.c.c(jp.tokyodisneyresort.portalapp.di.modules.P2.a(c2, this.a.V));
            this.i = p015f7.c.c(jp.tokyodisneyresort.portalapp.di.modules.L2.a(c2, this.a.V));
            this.j = p015f7.c.c(jp.tokyodisneyresort.portalapp.di.modules.H2.a(c2, this.a.V));
            f fVarB = f.b(5).c(BaseScreenStore.class, this.a.W).c(PlayTabScreenStore.class, this.g).c(OthersTabScreenStore.class, this.h).c(EatTabScreenStore.class, this.i).c(BuyTabScreenStore.class, this.j).b();
            this.k = fVarB;
            jp.tokyodisneyresort.portalapp.di.modules.B0 b0A = jp.tokyodisneyresort.portalapp.di.modules.B0.a(fVarB);
            this.l = b0A;
            this.m = p015f7.c.c(jp.tokyodisneyresort.portalapp.di.modules.S2.a(c2, this.f, b0A));
            h<l3> hVarC = p015f7.c.c(jp.tokyodisneyresort.portalapp.di.modules.Q2.a(c2, this.a.I0));
            this.n = hVarC;
            h<v9.A> hVarC2 = p015f7.c.c(v9.B.a(this.m, hVarC, this.a.V, this.a.g1, this.a.h1, this.a.k1));
            this.o = hVarC2;
            this.p = p015f7.c.c(jp.tokyodisneyresort.portalapp.di.modules.R2.a(c2, hVarC2));
            this.q = p015f7.c.c(jp.tokyodisneyresort.portalapp.di.modules.K2.a(c2, this.f, this.l));
            h<x8.E> hVarC3 = p015f7.c.c(jp.tokyodisneyresort.portalapp.di.modules.I2.a(c2, this.a.I0, this.a.z0));
            this.r = hVarC3;
            h<q9.H> hVarC4 = p015f7.c.c(q9.I.a(this.q, hVarC3, this.a.V, this.a.g1, this.a.h1, this.a.k1));
            this.s = hVarC4;
            this.t = p015f7.c.c(jp.tokyodisneyresort.portalapp.di.modules.J2.a(c2, hVarC4));
            this.u = p015f7.c.c(jp.tokyodisneyresort.portalapp.di.modules.G2.a(c2, this.f, this.l));
            h<x8.p> hVarC5 = p015f7.c.c(jp.tokyodisneyresort.portalapp.di.modules.E2.a(c2, this.a.I0, this.a.A2, this.a.t2));
            this.v = hVarC5;
            h<p9.F> hVarC6 = p015f7.c.c(p9.G.a(this.u, hVarC5, this.a.V, this.a.g1, this.a.k1));
            this.w = hVarC6;
            this.x = p015f7.c.c(jp.tokyodisneyresort.portalapp.di.modules.F2.a(c2, hVarC6));
        }

        /* JADX WARN: Multi-variable type inference failed */
        private jp.tokyodisneyresort.portalapp.ui.main.b c(jp.tokyodisneyresort.portalapp.ui.main.b bVar) {
            o9.M1.j(bVar, this.c.get());
            o9.M1.i(bVar, this.d.get());
            o9.M1.a(bVar, this.e.get());
            o9.M1.l(bVar, (o4) this.a.P1.get());
            o9.M1.n(bVar, (UserStoreWrapper) this.a.h1.get());
            o9.M1.m(bVar, (q) this.a.Q1.get());
            o9.M1.g(bVar, (q) this.a.t1.get());
            o9.M1.f(bVar, (s1) this.a.s1.get());
            o9.M1.h(bVar, (LocationStoreWrapper) this.a.g1.get());
            o9.M1.d(bVar, (FilterStoreWrapper) this.a.n1.get());
            o9.M1.e(bVar, (p069w7.U) this.a.k1.get());
            o9.M1.k(bVar, this.p.get());
            o9.M1.c(bVar, this.t.get());
            o9.M1.b(bVar, this.x.get());
            return bVar;
        }

        @Override // p077y7.k
        public void a(jp.tokyodisneyresort.portalapp.ui.main.b bVar) {
            c(bVar);
        }

        private P0(C2186a c2186a, jp.tokyodisneyresort.portalapp.di.modules.C2 c2) {
            this.b = this;
            this.a = c2186a;
            b(c2);
        }
    }

    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class P1 implements Z6 {
        private final C2186a a;
        private final P1 b;
        private h<androidx.lifecycle.I> c;
        private h<D4.a> d;
        private h<E4.a> e;
        private h<PhotoMapActivity> f;
        private h g;
        private h<androidx.lifecycle.K.b> h;
        private h<PhotoMapScreenStore> i;
        private h<g3> j;

        /* JADX INFO: compiled from: DaggerApplicationComponent.java */
        class a implements h<D4.a> {
            a() {
            }

            @Override // p042o7.b
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public D4.a get() {
                return new Q1(P1.this.a, P1.this.b);
            }
        }

        /* JADX INFO: compiled from: DaggerApplicationComponent.java */
        class b implements h<E4.a> {
            b() {
            }

            @Override // p042o7.b
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public E4.a get() {
                return new S1(P1.this.a, P1.this.b);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public DispatchingAndroidInjector<Object> g() {
            return dagger.android.b.a(k(), AbstractC1926u.l());
        }

        private void h(C4 c4, PhotoMapActivity photoMapActivity) {
            this.c = p015f7.c.c(H4.a(c4, this.a.V));
            this.d = new a();
            this.e = new b();
            this.f = e.a(photoMapActivity);
            f fVarB = f.b(2).c(BaseScreenStore.class, this.a.W).c(PhotoMapScreenStore.class, this.c).b();
            this.g = fVarB;
            jp.tokyodisneyresort.portalapp.di.modules.B0 b0A = jp.tokyodisneyresort.portalapp.di.modules.B0.a(fVarB);
            this.h = b0A;
            this.i = p015f7.c.c(G4.a(c4, this.f, b0A));
            this.j = p015f7.c.c(F4.a(c4, this.a.I0, this.a.l2, this.a.r1));
        }

        /* JADX WARN: Multi-variable type inference failed */
        private PhotoMapActivity j(PhotoMapActivity photoMapActivity) {
            r0.m(photoMapActivity, m());
            r0.f(photoMapActivity, this.a.u1());
            r0.a(photoMapActivity, (d) this.a.V.get());
            r0.k(photoMapActivity, (NewsStoreWrapper) this.a.N0.get());
            r0.i(photoMapActivity, (x8.R2) this.a.Q0.get());
            r0.j(photoMapActivity, (q) this.a.R0.get());
            r0.d(photoMapActivity, (BaseFastPassStoreWrapper) this.a.S0.get());
            r0.b(photoMapActivity, (x8.d) this.a.e1.get());
            r0.c(photoMapActivity, (q) this.a.f1.get());
            r0.e(photoMapActivity, this.a.u1());
            r0.h(photoMapActivity, (LocationStoreWrapper) this.a.g1.get());
            r0.l(photoMapActivity, (UserStoreWrapper) this.a.h1.get());
            r0.g(photoMapActivity, (p069w7.U) this.a.k1.get());
            ea.h.a(photoMapActivity, g());
            ea.h.b(photoMapActivity, (d) this.a.V.get());
            ea.h.f(photoMapActivity, this.i.get());
            ea.h.e(photoMapActivity, this.j.get());
            ea.h.c(photoMapActivity, (s1) this.a.s1.get());
            ea.h.d(photoMapActivity, (q) this.a.t1.get());
            return photoMapActivity;
        }

        private Map<Class<?>, p042o7.b<dagger.android.a.InterfaceC0080a<?>>> k() {
            return AbstractC1926u.b(47).f(DebugSettingsActivity.class, this.a.c).f(MainActivity.class, this.a.d).f(LoginActivity.class, this.a.e).f(LoginOneIDActivity.class, this.a.f).f(AvatarSelectActivity.class, this.a.g).f(TicketDetailActivity.class, this.a.h).f(ParkInformationActivity.class, this.a.i).f(NewsListActivity.class, this.a.j).f(PhotoKeyActivity.class, this.a.k).f(PhotoActivity.class, this.a.l).f(PhotoMapActivity.class, this.a.m).f(TicketQRScanActivity.class, this.a.n).f(EntryRequestActivity.class, this.a.o).f(EntryRequestInfoActivity.class, this.a.p).f(RefactoredFastPassActivity.class, this.a.q).f(PriorityPassActivity.class, this.a.r).f(OnlineCheckInActivity.class, this.a.s).f(PushLoadingActivity.class, this.a.t).f(DetailActivity.class, this.a.u).f(DetailMapActivity.class, this.a.v).f(FacilityDetailActivity.class, this.a.w).f(ExperienceShareActivity.class, this.a.x).f(FutureMultiAssignActivity.class, this.a.y).f(TpsTicketSelectActivity.class, this.a.z).f(NicknameChangeActivity.class, this.a.A).f(NewsDetailActivity.class, this.a.B).f(TpsWebViewActivity.class, this.a.C).f(Tvc2WebViewActivity.class, this.a.D).f(UserSettingsActivity.class, this.a.E).f(M8.b.class, this.a.F).f(PurchaseHistoryActivity.class, this.a.G).f(PremierAccessActivity.class, this.a.H).f(RecommendFoodsDetailActivity.class, this.a.I).f(MobileOrderWebViewActivity.class, this.a.J).f(MobileOrderConflictActivity.class, this.a.K).f(MobileOrderTicketSelectActivity.class, this.a.L).f(MessageDetailActivity.class, this.a.M).f(MessageListActivity.class, this.a.N).f(FunderfulQRScanActivity.class, this.a.O).f(SpotLightDetailActivity.class, this.a.P).f(UseDateSelectActivity.class, this.a.Q).f(NotificationSettingsActivity.class, this.a.R).f(BrazeRoutingActivity.class, this.a.S).f(GoodsBarcodeScanActivity.class, this.a.T).f(JoinGroupIdActivity.class, this.a.U).f(PhotoMapFragment.class, this.d).f(PhotoMapListFragment.class, this.e).a();
        }

        private Map<Class<? extends androidx.lifecycle.I>, p042o7.b<androidx.lifecycle.I>> l() {
            return AbstractC1926u.n(BaseScreenStore.class, this.a.W, PhotoMapScreenStore.class, this.c);
        }

        private androidx.lifecycle.K.b m() {
            return jp.tokyodisneyresort.portalapp.di.modules.B0.c(l());
        }

        @Override // dagger.android.a
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public void a(PhotoMapActivity photoMapActivity) {
            j(photoMapActivity);
        }

        private P1(C2186a c2186a, C4 c4, PhotoMapActivity photoMapActivity) {
            this.b = this;
            this.a = c2186a;
            h(c4, photoMapActivity);
        }
    }

    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class P2 implements I6.a {
        private final C2186a a;

        @Override // dagger.android.a.InterfaceC0080a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public I6 a(RefactoredFastPassActivity refactoredFastPassActivity) {
            g.b(refactoredFastPassActivity);
            return new Q2(this.a, new C1647a6(), refactoredFastPassActivity);
        }

        private P2(C2186a c2186a) {
            this.a = c2186a;
        }
    }

    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class Q implements InterfaceC1732k1.a {
        private final C2186a a;
        private final N b;

        @Override // dagger.android.a.InterfaceC0080a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public InterfaceC1732k1 a(EntryRequestConflictFragment entryRequestConflictFragment) {
            g.b(entryRequestConflictFragment);
            return new R(this.a, this.b, entryRequestConflictFragment);
        }

        private Q(C2186a c2186a, N n) {
            this.a = c2186a;
            this.b = n;
        }
    }

    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class Q0 implements O6.a {
        private final C2186a a;

        @Override // dagger.android.a.InterfaceC0080a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public O6 a(MessageDetailActivity messageDetailActivity) {
            g.b(messageDetailActivity);
            return new R0(this.a, new jp.tokyodisneyresort.portalapp.di.modules.V2(), messageDetailActivity);
        }

        private Q0(C2186a c2186a) {
            this.a = c2186a;
        }
    }

    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class Q1 implements D4.a {
        private final C2186a a;
        private final P1 b;

        @Override // dagger.android.a.InterfaceC0080a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public D4 a(PhotoMapFragment photoMapFragment) {
            g.b(photoMapFragment);
            return new R1(this.a, this.b, photoMapFragment);
        }

        private Q1(C2186a c2186a, P1 p1) {
            this.a = c2186a;
            this.b = p1;
        }
    }

    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class Q2 implements I6 {
        private final C2186a a;
        private final Q2 b;
        private h<androidx.lifecycle.I> c;
        private h<InterfaceC1683e6.a> d;
        private h<InterfaceC1656b6.a> e;
        private h<InterfaceC1692f6.a> f;
        private h<InterfaceC1674d6.a> g;
        private h<InterfaceC1665c6.a> h;
        private h<InterfaceC1710h6.a> i;
        private h<InterfaceC1701g6.a> j;
        private h<RefactoredFastPassActivity> k;
        private h l;
        private h<androidx.lifecycle.K.b> m;
        private h<RefactoredFastPassScreenStore> n;
        private h<c8.e> o;
        private h<x8.v3> p;
        private h<TicketSelectScreenStore> q;
        private h<y8.b> r;
        private h<FacilitySelectScreenStore> s;
        private h<FacilityDetailScreenStore> t;
        private h<z8.b> u;
        private h<ContentTimeSelectScreenShareStore> v;

        /* JADX INFO: compiled from: DaggerApplicationComponent.java */
        class a implements h<InterfaceC1683e6.a> {
            a() {
            }

            @Override // p042o7.b
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public InterfaceC1683e6.a get() {
                return new V2(Q2.this.a, Q2.this.b);
            }
        }

        /* JADX INFO: compiled from: DaggerApplicationComponent.java */
        class b implements h<InterfaceC1656b6.a> {
            b() {
            }

            @Override // p042o7.b
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public InterfaceC1656b6.a get() {
                return new o3(Q2.this.a, Q2.this.b);
            }
        }

        /* JADX INFO: renamed from: y7.c$Q2$c, reason: collision with other inner class name */
        /* JADX INFO: compiled from: DaggerApplicationComponent.java */
        class C0128c implements h<InterfaceC1692f6.a> {
            C0128c() {
            }

            @Override // p042o7.b
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public InterfaceC1692f6.a get() {
                return new C2266m3(Q2.this.a, Q2.this.b);
            }
        }

        /* JADX INFO: compiled from: DaggerApplicationComponent.java */
        class d implements h<InterfaceC1674d6.a> {
            d() {
            }

            @Override // p042o7.b
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public InterfaceC1674d6.a get() {
                return new T2(Q2.this.a, Q2.this.b);
            }
        }

        /* JADX INFO: compiled from: DaggerApplicationComponent.java */
        class e implements h<InterfaceC1665c6.a> {
            e() {
            }

            @Override // p042o7.b
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public InterfaceC1665c6.a get() {
                return new R2(Q2.this.a, Q2.this.b);
            }
        }

        /* JADX INFO: compiled from: DaggerApplicationComponent.java */
        class f implements h<InterfaceC1710h6.a> {
            f() {
            }

            @Override // p042o7.b
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public InterfaceC1710h6.a get() {
                return new s3(Q2.this.a, Q2.this.b);
            }
        }

        /* JADX INFO: compiled from: DaggerApplicationComponent.java */
        class g implements h<InterfaceC1701g6.a> {
            g() {
            }

            @Override // p042o7.b
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public InterfaceC1701g6.a get() {
                return new q3(Q2.this.a, Q2.this.b);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public DispatchingAndroidInjector<Object> m() {
            return dagger.android.b.a(q(), AbstractC1926u.l());
        }

        private void n(C1647a6 c1647a6, RefactoredFastPassActivity refactoredFastPassActivity) {
            this.c = p015f7.c.c(C1773o6.a(c1647a6, this.a.V));
            this.d = new a();
            this.e = new b();
            this.f = new C0128c();
            this.g = new d();
            this.h = new e();
            this.i = new f();
            this.j = new g();
            this.k = p015f7.e.a(refactoredFastPassActivity);
            p015f7.f fVarB = p015f7.f.b(2).c(BaseScreenStore.class, this.a.W).c(RefactoredFastPassScreenStore.class, this.c).b();
            this.l = fVarB;
            jp.tokyodisneyresort.portalapp.di.modules.B0 b0A = jp.tokyodisneyresort.portalapp.di.modules.B0.a(fVarB);
            this.m = b0A;
            this.n = p015f7.c.c(C1764n6.a(c1647a6, this.k, b0A));
            this.o = c8.f.a(this.a.D1, this.a.z1, this.a.Z0, this.a.I0, this.a.d1, this.a.D0);
            this.p = p015f7.c.c(C1755m6.a(c1647a6, this.a.Z0, this.a.z1, this.a.d1, this.a.I0, this.a.L1, this.a.n2, this.a.D0, this.o, this.a.f2, this.a.r1));
            this.q = p015f7.c.c(C1791q6.a(c1647a6, this.n));
            this.r = p015f7.c.c(C1782p6.a(c1647a6, this.p));
            this.s = p015f7.c.c(C1746l6.a(c1647a6, this.n));
            this.t = p015f7.c.c(C1737k6.a(c1647a6, this.n));
            this.u = p015f7.c.c(C1719i6.a(c1647a6, this.p));
            this.v = p015f7.c.c(C1728j6.a(c1647a6, this.n));
        }

        /* JADX WARN: Multi-variable type inference failed */
        private RefactoredFastPassActivity p(RefactoredFastPassActivity refactoredFastPassActivity) {
            r0.m(refactoredFastPassActivity, s());
            r0.f(refactoredFastPassActivity, this.a.u1());
            r0.a(refactoredFastPassActivity, (w8.d) this.a.V.get());
            r0.k(refactoredFastPassActivity, (NewsStoreWrapper) this.a.N0.get());
            r0.i(refactoredFastPassActivity, (x8.R2) this.a.Q0.get());
            r0.j(refactoredFastPassActivity, (q) this.a.R0.get());
            r0.d(refactoredFastPassActivity, (BaseFastPassStoreWrapper) this.a.S0.get());
            r0.b(refactoredFastPassActivity, (x8.d) this.a.e1.get());
            r0.c(refactoredFastPassActivity, (q) this.a.f1.get());
            r0.e(refactoredFastPassActivity, this.a.u1());
            r0.h(refactoredFastPassActivity, (LocationStoreWrapper) this.a.g1.get());
            r0.l(refactoredFastPassActivity, (UserStoreWrapper) this.a.h1.get());
            r0.g(refactoredFastPassActivity, (p069w7.U) this.a.k1.get());
            e9.w.b(refactoredFastPassActivity, m());
            e9.w.c(refactoredFastPassActivity, (w8.d) this.a.V.get());
            e9.w.d(refactoredFastPassActivity, this.n.get());
            e9.w.a(refactoredFastPassActivity, this.p.get());
            return refactoredFastPassActivity;
        }

        private Map<Class<?>, p042o7.b<dagger.android.a.InterfaceC0080a<?>>> q() {
            return AbstractC1926u.b(52).f(DebugSettingsActivity.class, this.a.c).f(MainActivity.class, this.a.d).f(LoginActivity.class, this.a.e).f(LoginOneIDActivity.class, this.a.f).f(AvatarSelectActivity.class, this.a.g).f(TicketDetailActivity.class, this.a.h).f(ParkInformationActivity.class, this.a.i).f(NewsListActivity.class, this.a.j).f(PhotoKeyActivity.class, this.a.k).f(PhotoActivity.class, this.a.l).f(PhotoMapActivity.class, this.a.m).f(TicketQRScanActivity.class, this.a.n).f(EntryRequestActivity.class, this.a.o).f(EntryRequestInfoActivity.class, this.a.p).f(RefactoredFastPassActivity.class, this.a.q).f(PriorityPassActivity.class, this.a.r).f(OnlineCheckInActivity.class, this.a.s).f(PushLoadingActivity.class, this.a.t).f(DetailActivity.class, this.a.u).f(DetailMapActivity.class, this.a.v).f(FacilityDetailActivity.class, this.a.w).f(ExperienceShareActivity.class, this.a.x).f(FutureMultiAssignActivity.class, this.a.y).f(TpsTicketSelectActivity.class, this.a.z).f(NicknameChangeActivity.class, this.a.A).f(NewsDetailActivity.class, this.a.B).f(TpsWebViewActivity.class, this.a.C).f(Tvc2WebViewActivity.class, this.a.D).f(UserSettingsActivity.class, this.a.E).f(M8.b.class, this.a.F).f(PurchaseHistoryActivity.class, this.a.G).f(PremierAccessActivity.class, this.a.H).f(RecommendFoodsDetailActivity.class, this.a.I).f(MobileOrderWebViewActivity.class, this.a.J).f(MobileOrderConflictActivity.class, this.a.K).f(MobileOrderTicketSelectActivity.class, this.a.L).f(MessageDetailActivity.class, this.a.M).f(MessageListActivity.class, this.a.N).f(FunderfulQRScanActivity.class, this.a.O).f(SpotLightDetailActivity.class, this.a.P).f(UseDateSelectActivity.class, this.a.Q).f(NotificationSettingsActivity.class, this.a.R).f(BrazeRoutingActivity.class, this.a.S).f(GoodsBarcodeScanActivity.class, this.a.T).f(JoinGroupIdActivity.class, this.a.U).f(RefactoredFastPassTicketSelectFragment.class, this.d).f(StandbyPassFacilitySelectFragment.class, this.e).f(StandbyPassFacilityDetailFragment.class, this.f).f(RefactoredFastPassConflictFragment.class, this.g).f(RefactoredFastPassConfirmFragment.class, this.h).f(StandbyPassTimeSelectFragment.class, this.i).f(StandbyPassTicketConfirmFragment.class, this.j).a();
        }

        private Map<Class<? extends androidx.lifecycle.I>, p042o7.b<androidx.lifecycle.I>> r() {
            return AbstractC1926u.n(BaseScreenStore.class, this.a.W, RefactoredFastPassScreenStore.class, this.c);
        }

        private androidx.lifecycle.K.b s() {
            return jp.tokyodisneyresort.portalapp.di.modules.B0.c(r());
        }

        @Override // dagger.android.a
        /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
        public void a(RefactoredFastPassActivity refactoredFastPassActivity) {
            p(refactoredFastPassActivity);
        }

        private Q2(C2186a c2186a, C1647a6 c1647a6, RefactoredFastPassActivity refactoredFastPassActivity) {
            this.b = this;
            this.a = c2186a;
            n(c1647a6, refactoredFastPassActivity);
        }
    }

    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class R implements InterfaceC1732k1 {
        private final C2186a a;
        private final N b;
        private final R c;

        /* JADX WARN: Multi-variable type inference failed */
        private EntryRequestConflictFragment c(EntryRequestConflictFragment entryRequestConflictFragment) {
            p012e7.c.a(entryRequestConflictFragment, this.b.g());
            W8.P.b(entryRequestConflictFragment, (d) this.a.V.get());
            W8.P.d(entryRequestConflictFragment, (EntryRequestScreenStore) this.b.o.get());
            W8.P.a(entryRequestConflictFragment, (x8.P) this.b.l.get());
            W8.P.c(entryRequestConflictFragment, (p069w7.U) this.a.k1.get());
            return entryRequestConflictFragment;
        }

        @Override // dagger.android.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(EntryRequestConflictFragment entryRequestConflictFragment) {
            c(entryRequestConflictFragment);
        }

        private R(C2186a c2186a, N n, EntryRequestConflictFragment entryRequestConflictFragment) {
            this.c = this;
            this.a = c2186a;
            this.b = n;
        }
    }

    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class R0 implements O6 {
        private final C2186a a;
        private final R0 b;
        private h<androidx.lifecycle.I> c;
        private h<MessageDetailActivity> d;
        private h e;
        private h<androidx.lifecycle.K.b> f;
        private h<MessageDetailScreenStore> g;
        private h<x8.J1> h;

        private void b(jp.tokyodisneyresort.portalapp.di.modules.V2 v2, MessageDetailActivity messageDetailActivity) {
            this.c = p015f7.c.c(jp.tokyodisneyresort.portalapp.di.modules.X2.a(v2, this.a.V));
            this.d = e.a(messageDetailActivity);
            f fVarB = f.b(2).c(BaseScreenStore.class, this.a.W).c(MessageDetailScreenStore.class, this.c).b();
            this.e = fVarB;
            jp.tokyodisneyresort.portalapp.di.modules.B0 b0A = jp.tokyodisneyresort.portalapp.di.modules.B0.a(fVarB);
            this.f = b0A;
            this.g = p015f7.c.c(jp.tokyodisneyresort.portalapp.di.modules.W2.a(v2, this.d, b0A));
            this.h = p015f7.c.c(x8.K1.a(this.a.v2, this.a.I0, this.a.t2));
        }

        /* JADX WARN: Multi-variable type inference failed */
        private MessageDetailActivity d(MessageDetailActivity messageDetailActivity) {
            r0.m(messageDetailActivity, f());
            r0.f(messageDetailActivity, this.a.u1());
            r0.a(messageDetailActivity, (d) this.a.V.get());
            r0.k(messageDetailActivity, (NewsStoreWrapper) this.a.N0.get());
            r0.i(messageDetailActivity, (x8.R2) this.a.Q0.get());
            r0.j(messageDetailActivity, (q) this.a.R0.get());
            r0.d(messageDetailActivity, (BaseFastPassStoreWrapper) this.a.S0.get());
            r0.b(messageDetailActivity, (x8.d) this.a.e1.get());
            r0.c(messageDetailActivity, (q) this.a.f1.get());
            r0.e(messageDetailActivity, this.a.u1());
            r0.h(messageDetailActivity, (LocationStoreWrapper) this.a.g1.get());
            r0.l(messageDetailActivity, (UserStoreWrapper) this.a.h1.get());
            r0.g(messageDetailActivity, (p069w7.U) this.a.k1.get());
            y9.s.c(messageDetailActivity, this.g.get());
            y9.s.b(messageDetailActivity, (d) this.a.V.get());
            y9.s.a(messageDetailActivity, this.h.get());
            return messageDetailActivity;
        }

        private Map<Class<? extends androidx.lifecycle.I>, b<androidx.lifecycle.I>> e() {
            return AbstractC1926u.n(BaseScreenStore.class, this.a.W, MessageDetailScreenStore.class, this.c);
        }

        private androidx.lifecycle.K.b f() {
            return jp.tokyodisneyresort.portalapp.di.modules.B0.c(e());
        }

        @Override // dagger.android.a
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void a(MessageDetailActivity messageDetailActivity) {
            d(messageDetailActivity);
        }

        private R0(C2186a c2186a, jp.tokyodisneyresort.portalapp.di.modules.V2 v2, MessageDetailActivity messageDetailActivity) {
            this.b = this;
            this.a = c2186a;
            b(v2, messageDetailActivity);
        }
    }

    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class R1 implements D4 {
        private final C2186a a;
        private final P1 b;
        private final R1 c;

        /* JADX WARN: Multi-variable type inference failed */
        private PhotoMapFragment c(PhotoMapFragment photoMapFragment) {
            p012e7.c.a(photoMapFragment, this.b.g());
            n.a(photoMapFragment, (d) this.a.V.get());
            n.g(photoMapFragment, (PhotoMapScreenStore) this.b.i.get());
            n.f(photoMapFragment, (g3) this.b.j.get());
            n.b(photoMapFragment, (p069w7.U) this.a.k1.get());
            n.d(photoMapFragment, (q) this.a.t1.get());
            n.c(photoMapFragment, (s1) this.a.s1.get());
            n.e(photoMapFragment, (LocationStoreWrapper) this.a.g1.get());
            return photoMapFragment;
        }

        @Override // dagger.android.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(PhotoMapFragment photoMapFragment) {
            c(photoMapFragment);
        }

        private R1(C2186a c2186a, P1 p1, PhotoMapFragment photoMapFragment) {
            this.c = this;
            this.a = c2186a;
            this.b = p1;
        }
    }

    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class R2 implements InterfaceC1665c6.a {
        private final C2186a a;
        private final Q2 b;

        @Override // dagger.android.a.InterfaceC0080a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public InterfaceC1665c6 a(RefactoredFastPassConfirmFragment refactoredFastPassConfirmFragment) {
            g.b(refactoredFastPassConfirmFragment);
            return new S2(this.a, this.b, refactoredFastPassConfirmFragment);
        }

        private R2(C2186a c2186a, Q2 q2) {
            this.a = c2186a;
            this.b = q2;
        }
    }

    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class S implements InterfaceC1741l1.a {
        private final C2186a a;
        private final N b;

        @Override // dagger.android.a.InterfaceC0080a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public InterfaceC1741l1 a(EntryRequestDetailFragment entryRequestDetailFragment) {
            g.b(entryRequestDetailFragment);
            return new T(this.a, this.b, entryRequestDetailFragment);
        }

        private S(C2186a c2186a, N n) {
            this.a = c2186a;
            this.b = n;
        }
    }

    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class S0 implements P6.a {
        private final C2186a a;

        @Override // dagger.android.a.InterfaceC0080a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public P6 a(MessageListActivity messageListActivity) {
            g.b(messageListActivity);
            return new T0(this.a, new jp.tokyodisneyresort.portalapp.di.modules.Y2(), messageListActivity);
        }

        private S0(C2186a c2186a) {
            this.a = c2186a;
        }
    }

    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class S1 implements E4.a {
        private final C2186a a;
        private final P1 b;

        @Override // dagger.android.a.InterfaceC0080a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public E4 a(PhotoMapListFragment photoMapListFragment) {
            g.b(photoMapListFragment);
            return new T1(this.a, this.b, photoMapListFragment);
        }

        private S1(C2186a c2186a, P1 p1) {
            this.a = c2186a;
            this.b = p1;
        }
    }

    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class S2 implements InterfaceC1665c6 {
        private final C2186a a;
        private final Q2 b;
        private final S2 c;

        private RefactoredFastPassConfirmFragment c(RefactoredFastPassConfirmFragment refactoredFastPassConfirmFragment) {
            p012e7.c.a(refactoredFastPassConfirmFragment, this.b.m());
            e9.H.b(refactoredFastPassConfirmFragment, (d) this.a.V.get());
            e9.H.c(refactoredFastPassConfirmFragment, (RefactoredFastPassScreenStore) this.b.n.get());
            e9.H.a(refactoredFastPassConfirmFragment, (x8.v3) this.b.p.get());
            return refactoredFastPassConfirmFragment;
        }

        @Override // dagger.android.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(RefactoredFastPassConfirmFragment refactoredFastPassConfirmFragment) {
            c(refactoredFastPassConfirmFragment);
        }

        private S2(C2186a c2186a, Q2 q2, RefactoredFastPassConfirmFragment refactoredFastPassConfirmFragment) {
            this.c = this;
            this.a = c2186a;
            this.b = q2;
        }
    }

    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class T implements InterfaceC1741l1 {
        private final C2186a a;
        private final N b;
        private final T c;

        /* JADX WARN: Multi-variable type inference failed */
        private EntryRequestDetailFragment c(EntryRequestDetailFragment entryRequestDetailFragment) {
            p012e7.c.a(entryRequestDetailFragment, this.b.g());
            W8.T.b(entryRequestDetailFragment, (d) this.a.V.get());
            W8.T.e(entryRequestDetailFragment, (EntryRequestScreenStore) this.b.o.get());
            W8.T.a(entryRequestDetailFragment, (x8.P) this.b.l.get());
            W8.T.d(entryRequestDetailFragment, (LocationStoreWrapper) this.a.g1.get());
            W8.T.c(entryRequestDetailFragment, (p069w7.U) this.a.k1.get());
            return entryRequestDetailFragment;
        }

        @Override // dagger.android.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(EntryRequestDetailFragment entryRequestDetailFragment) {
            c(entryRequestDetailFragment);
        }

        private T(C2186a c2186a, N n, EntryRequestDetailFragment entryRequestDetailFragment) {
            this.c = this;
            this.a = c2186a;
            this.b = n;
        }
    }

    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class T0 implements P6 {
        private final C2186a a;
        private final T0 b;
        private h<androidx.lifecycle.I> c;
        private h<MessageListActivity> d;
        private h e;
        private h<androidx.lifecycle.K.b> f;
        private h<MessageListScreenStore> g;
        private h<x8.L1> h;

        private void b(jp.tokyodisneyresort.portalapp.di.modules.Y2 y2, MessageListActivity messageListActivity) {
            this.c = p015f7.c.c(C1644a3.a(y2, this.a.V));
            this.d = e.a(messageListActivity);
            f fVarB = f.b(2).c(BaseScreenStore.class, this.a.W).c(MessageListScreenStore.class, this.c).b();
            this.e = fVarB;
            jp.tokyodisneyresort.portalapp.di.modules.B0 b0A = jp.tokyodisneyresort.portalapp.di.modules.B0.a(fVarB);
            this.f = b0A;
            this.g = p015f7.c.c(jp.tokyodisneyresort.portalapp.di.modules.Z2.a(y2, this.d, b0A));
            this.h = p015f7.c.c(x8.M1.a(this.a.v2, this.a.B1));
        }

        /* JADX WARN: Multi-variable type inference failed */
        private MessageListActivity d(MessageListActivity messageListActivity) {
            r0.m(messageListActivity, f());
            r0.f(messageListActivity, this.a.u1());
            r0.a(messageListActivity, (d) this.a.V.get());
            r0.k(messageListActivity, (NewsStoreWrapper) this.a.N0.get());
            r0.i(messageListActivity, (x8.R2) this.a.Q0.get());
            r0.j(messageListActivity, (q) this.a.R0.get());
            r0.d(messageListActivity, (BaseFastPassStoreWrapper) this.a.S0.get());
            r0.b(messageListActivity, (x8.d) this.a.e1.get());
            r0.c(messageListActivity, (q) this.a.f1.get());
            r0.e(messageListActivity, this.a.u1());
            r0.h(messageListActivity, (LocationStoreWrapper) this.a.g1.get());
            r0.l(messageListActivity, (UserStoreWrapper) this.a.h1.get());
            r0.g(messageListActivity, (p069w7.U) this.a.k1.get());
            y9.w.c(messageListActivity, this.g.get());
            y9.w.b(messageListActivity, (d) this.a.V.get());
            y9.w.a(messageListActivity, this.h.get());
            return messageListActivity;
        }

        private Map<Class<? extends androidx.lifecycle.I>, b<androidx.lifecycle.I>> e() {
            return AbstractC1926u.n(BaseScreenStore.class, this.a.W, MessageListScreenStore.class, this.c);
        }

        private androidx.lifecycle.K.b f() {
            return jp.tokyodisneyresort.portalapp.di.modules.B0.c(e());
        }

        @Override // dagger.android.a
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void a(MessageListActivity messageListActivity) {
            d(messageListActivity);
        }

        private T0(C2186a c2186a, jp.tokyodisneyresort.portalapp.di.modules.Y2 y2, MessageListActivity messageListActivity) {
            this.b = this;
            this.a = c2186a;
            b(y2, messageListActivity);
        }
    }

    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class T1 implements E4 {
        private final C2186a a;
        private final P1 b;
        private final T1 c;

        /* JADX WARN: Multi-variable type inference failed */
        private PhotoMapListFragment c(PhotoMapListFragment photoMapListFragment) {
            p012e7.c.a(photoMapListFragment, this.b.g());
            fa.i.a(photoMapListFragment, (d) this.a.V.get());
            fa.i.e(photoMapListFragment, (PhotoMapScreenStore) this.b.i.get());
            fa.i.d(photoMapListFragment, (g3) this.b.j.get());
            fa.i.b(photoMapListFragment, (p069w7.U) this.a.k1.get());
            fa.i.c(photoMapListFragment, (LocationStoreWrapper) this.a.g1.get());
            return photoMapListFragment;
        }

        @Override // dagger.android.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(PhotoMapListFragment photoMapListFragment) {
            c(photoMapListFragment);
        }

        private T1(C2186a c2186a, P1 p1, PhotoMapListFragment photoMapListFragment) {
            this.c = this;
            this.a = c2186a;
            this.b = p1;
        }
    }

    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class T2 implements InterfaceC1674d6.a {
        private final C2186a a;
        private final Q2 b;

        @Override // dagger.android.a.InterfaceC0080a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public InterfaceC1674d6 a(RefactoredFastPassConflictFragment refactoredFastPassConflictFragment) {
            g.b(refactoredFastPassConflictFragment);
            return new U2(this.a, this.b, refactoredFastPassConflictFragment);
        }

        private T2(C2186a c2186a, Q2 q2) {
            this.a = c2186a;
            this.b = q2;
        }
    }

    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class U implements F6.a {
        private final C2186a a;

        @Override // dagger.android.a.InterfaceC0080a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public F6 a(EntryRequestInfoActivity entryRequestInfoActivity) {
            g.b(entryRequestInfoActivity);
            return new V(this.a, new C1660c1(), entryRequestInfoActivity);
        }

        private U(C2186a c2186a) {
            this.a = c2186a;
        }
    }

    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class U0 implements InterfaceC1717i4.a {
        private final C2186a a;
        private final C2273o1 b;

        @Override // dagger.android.a.InterfaceC0080a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public InterfaceC1717i4 a(MinimumAttendFragment minimumAttendFragment) {
            g.b(minimumAttendFragment);
            return new V0(this.a, this.b, minimumAttendFragment);
        }

        private U0(C2186a c2186a, C2273o1 c2273o1) {
            this.a = c2186a;
            this.b = c2273o1;
        }
    }

    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class U1 implements U4.a {
        private final C2186a a;
        private final J1 b;

        @Override // dagger.android.a.InterfaceC0080a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public U4 a(PhotoPurchaseHistoryListFragment photoPurchaseHistoryListFragment) {
            g.b(photoPurchaseHistoryListFragment);
            return new V1(this.a, this.b, photoPurchaseHistoryListFragment);
        }

        private U1(C2186a c2186a, J1 j1) {
            this.a = c2186a;
            this.b = j1;
        }
    }

    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class U2 implements InterfaceC1674d6 {
        private final C2186a a;
        private final Q2 b;
        private final U2 c;

        private RefactoredFastPassConflictFragment c(RefactoredFastPassConflictFragment refactoredFastPassConflictFragment) {
            p012e7.c.a(refactoredFastPassConflictFragment, this.b.m());
            e9.N.b(refactoredFastPassConflictFragment, (d) this.a.V.get());
            e9.N.c(refactoredFastPassConflictFragment, (RefactoredFastPassScreenStore) this.b.n.get());
            e9.N.a(refactoredFastPassConflictFragment, (x8.v3) this.b.p.get());
            return refactoredFastPassConflictFragment;
        }

        @Override // dagger.android.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(RefactoredFastPassConflictFragment refactoredFastPassConflictFragment) {
            c(refactoredFastPassConflictFragment);
        }

        private U2(C2186a c2186a, Q2 q2, RefactoredFastPassConflictFragment refactoredFastPassConflictFragment) {
            this.c = this;
            this.a = c2186a;
            this.b = q2;
        }
    }

    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class V implements F6 {
        private final C2186a a;
        private final V b;
        private h<androidx.lifecycle.I> c;
        private h<EntryRequestInfoActivity> d;
        private h e;
        private h<androidx.lifecycle.K.b> f;
        private h<EntryRequestInfoScreenStore> g;
        private h<x8.M> h;

        private void b(C1660c1 c1660c1, EntryRequestInfoActivity entryRequestInfoActivity) {
            this.c = p015f7.c.c(C1678e1.a(c1660c1, this.a.V));
            this.d = e.a(entryRequestInfoActivity);
            f fVarB = f.b(2).c(BaseScreenStore.class, this.a.W).c(EntryRequestInfoScreenStore.class, this.c).b();
            this.e = fVarB;
            jp.tokyodisneyresort.portalapp.di.modules.B0 b0A = jp.tokyodisneyresort.portalapp.di.modules.B0.a(fVarB);
            this.f = b0A;
            this.g = p015f7.c.c(C1687f1.a(c1660c1, this.d, b0A));
            this.h = p015f7.c.c(C1669d1.a(c1660c1, this.a.z1));
        }

        /* JADX WARN: Multi-variable type inference failed */
        private EntryRequestInfoActivity d(EntryRequestInfoActivity entryRequestInfoActivity) {
            r0.m(entryRequestInfoActivity, f());
            r0.f(entryRequestInfoActivity, this.a.u1());
            r0.a(entryRequestInfoActivity, (d) this.a.V.get());
            r0.k(entryRequestInfoActivity, (NewsStoreWrapper) this.a.N0.get());
            r0.i(entryRequestInfoActivity, (x8.R2) this.a.Q0.get());
            r0.j(entryRequestInfoActivity, (q) this.a.R0.get());
            r0.d(entryRequestInfoActivity, (BaseFastPassStoreWrapper) this.a.S0.get());
            r0.b(entryRequestInfoActivity, (x8.d) this.a.e1.get());
            r0.c(entryRequestInfoActivity, (q) this.a.f1.get());
            r0.e(entryRequestInfoActivity, this.a.u1());
            r0.h(entryRequestInfoActivity, (LocationStoreWrapper) this.a.g1.get());
            r0.l(entryRequestInfoActivity, (UserStoreWrapper) this.a.h1.get());
            r0.g(entryRequestInfoActivity, (p069w7.U) this.a.k1.get());
            d0.b(entryRequestInfoActivity, (d) this.a.V.get());
            d0.c(entryRequestInfoActivity, this.g.get());
            d0.a(entryRequestInfoActivity, this.h.get());
            return entryRequestInfoActivity;
        }

        private Map<Class<? extends androidx.lifecycle.I>, b<androidx.lifecycle.I>> e() {
            return AbstractC1926u.n(BaseScreenStore.class, this.a.W, EntryRequestInfoScreenStore.class, this.c);
        }

        private androidx.lifecycle.K.b f() {
            return jp.tokyodisneyresort.portalapp.di.modules.B0.c(e());
        }

        @Override // dagger.android.a
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void a(EntryRequestInfoActivity entryRequestInfoActivity) {
            d(entryRequestInfoActivity);
        }

        private V(C2186a c2186a, C1660c1 c1660c1, EntryRequestInfoActivity entryRequestInfoActivity) {
            this.b = this;
            this.a = c2186a;
            b(c1660c1, entryRequestInfoActivity);
        }
    }

    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class V0 implements InterfaceC1717i4 {
        private final C2186a a;
        private final C2273o1 b;
        private final V0 c;

        /* JADX WARN: Multi-variable type inference failed */
        private MinimumAttendFragment c(MinimumAttendFragment minimumAttendFragment) {
            p012e7.c.a(minimumAttendFragment, this.b.f());
            E9.o.b(minimumAttendFragment, (p069w7.U) this.a.k1.get());
            E9.o.a(minimumAttendFragment, (d) this.a.V.get());
            E9.o.d(minimumAttendFragment, (OnlineCheckInScreenStore) this.b.q.get());
            E9.o.c(minimumAttendFragment, (x8.X2) this.a.p2.get());
            return minimumAttendFragment;
        }

        @Override // dagger.android.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(MinimumAttendFragment minimumAttendFragment) {
            c(minimumAttendFragment);
        }

        private V0(C2186a c2186a, C2273o1 c2273o1, MinimumAttendFragment minimumAttendFragment) {
            this.c = this;
            this.a = c2186a;
            this.b = c2273o1;
        }
    }

    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class V1 implements U4 {
        private final C2186a a;
        private final J1 b;
        private final V1 c;

        /* JADX WARN: Multi-variable type inference failed */
        private PhotoPurchaseHistoryListFragment c(PhotoPurchaseHistoryListFragment photoPurchaseHistoryListFragment) {
            p012e7.c.a(photoPurchaseHistoryListFragment, this.b.g());
            ba.i.a(photoPurchaseHistoryListFragment, (d) this.a.V.get());
            ba.i.d(photoPurchaseHistoryListFragment, (PhotoScreenStore) this.b.t.get());
            ba.i.c(photoPurchaseHistoryListFragment, (h3) this.b.u.get());
            ba.i.b(photoPurchaseHistoryListFragment, (p069w7.U) this.a.k1.get());
            return photoPurchaseHistoryListFragment;
        }

        @Override // dagger.android.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(PhotoPurchaseHistoryListFragment photoPurchaseHistoryListFragment) {
            c(photoPurchaseHistoryListFragment);
        }

        private V1(C2186a c2186a, J1 j1, PhotoPurchaseHistoryListFragment photoPurchaseHistoryListFragment) {
            this.c = this;
            this.a = c2186a;
            this.b = j1;
        }
    }

    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class V2 implements InterfaceC1683e6.a {
        private final C2186a a;
        private final Q2 b;

        @Override // dagger.android.a.InterfaceC0080a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public InterfaceC1683e6 a(RefactoredFastPassTicketSelectFragment refactoredFastPassTicketSelectFragment) {
            g.b(refactoredFastPassTicketSelectFragment);
            return new W2(this.a, this.b, refactoredFastPassTicketSelectFragment);
        }

        private V2(C2186a c2186a, Q2 q2) {
            this.a = c2186a;
            this.b = q2;
        }
    }

    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class W implements InterfaceC1750m1.a {
        private final C2186a a;
        private final N b;

        @Override // dagger.android.a.InterfaceC0080a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public InterfaceC1750m1 a(EntryRequestPreConfirmFragment entryRequestPreConfirmFragment) {
            g.b(entryRequestPreConfirmFragment);
            return new X(this.a, this.b, new C1696g1(), entryRequestPreConfirmFragment);
        }

        private W(C2186a c2186a, N n) {
            this.a = c2186a;
            this.b = n;
        }
    }

    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class W0 implements InterfaceC1648a7.a {
        private final C2186a a;

        @Override // dagger.android.a.InterfaceC0080a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public InterfaceC1648a7 a(MobileOrderConflictActivity mobileOrderConflictActivity) {
            g.b(mobileOrderConflictActivity);
            return new X0(this.a, new C1653b3(), mobileOrderConflictActivity);
        }

        private W0(C2186a c2186a) {
            this.a = c2186a;
        }
    }

    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class W1 implements n {
        private final C2186a a;
        private final W1 b;
        private h<PortalFirebaseMessagingStoreWrapper> c;
        private h<x8.n3> d;
        private h<q<D8.I>> e;

        private void b(Z4 z8) {
            this.c = p015f7.c.c(C1664c5.a(z8));
            this.d = p015f7.c.c(C1655b5.a(z8, this.a.Z0));
            this.e = p015f7.c.c(C1646a5.a(z8, this.c));
        }

        private PortalFirebaseMessagingService c(PortalFirebaseMessagingService portalFirebaseMessagingService) {
            g9.a.c(portalFirebaseMessagingService, this.c.get());
            g9.a.a(portalFirebaseMessagingService, this.d.get());
            g9.a.b(portalFirebaseMessagingService, this.e.get());
            return portalFirebaseMessagingService;
        }

        @Override // p077y7.n
        public void a(PortalFirebaseMessagingService portalFirebaseMessagingService) {
            c(portalFirebaseMessagingService);
        }

        private W1(C2186a c2186a, Z4 z8) {
            this.b = this;
            this.a = c2186a;
            b(z8);
        }
    }

    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class W2 implements InterfaceC1683e6 {
        private final C2186a a;
        private final Q2 b;
        private final W2 c;

        private RefactoredFastPassTicketSelectFragment c(RefactoredFastPassTicketSelectFragment refactoredFastPassTicketSelectFragment) {
            p012e7.c.a(refactoredFastPassTicketSelectFragment, this.b.m());
            P8.u.b(refactoredFastPassTicketSelectFragment, (TicketSelectScreenStore) this.b.q.get());
            P8.u.a(refactoredFastPassTicketSelectFragment, (y8.b) this.b.r.get());
            e9.P.a(refactoredFastPassTicketSelectFragment, (d) this.a.V.get());
            return refactoredFastPassTicketSelectFragment;
        }

        @Override // dagger.android.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(RefactoredFastPassTicketSelectFragment refactoredFastPassTicketSelectFragment) {
            c(refactoredFastPassTicketSelectFragment);
        }

        private W2(C2186a c2186a, Q2 q2, RefactoredFastPassTicketSelectFragment refactoredFastPassTicketSelectFragment) {
            this.c = this;
            this.a = c2186a;
            this.b = q2;
        }
    }

    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class X implements InterfaceC1750m1 {
        private final C2186a a;
        private final N b;
        private final X c;
        private h<EntryRequestPreConfirmFragment> d;
        private h<EntryRequestPreConfirmScreenStore> e;
        private h<x8.N> f;

        private void b(C1696g1 c1696g1, EntryRequestPreConfirmFragment entryRequestPreConfirmFragment) {
            p015f7.d dVarA = e.a(entryRequestPreConfirmFragment);
            this.d = dVarA;
            this.e = p015f7.c.c(C1705h1.a(c1696g1, dVarA, this.a.o2));
            this.f = p015f7.c.c(x8.O.a(this.a.I1));
        }

        /* JADX WARN: Multi-variable type inference failed */
        private EntryRequestPreConfirmFragment d(EntryRequestPreConfirmFragment entryRequestPreConfirmFragment) {
            p012e7.c.a(entryRequestPreConfirmFragment, this.b.g());
            W8.k0.b(entryRequestPreConfirmFragment, (d) this.a.V.get());
            W8.k0.d(entryRequestPreConfirmFragment, (EntryRequestScreenStore) this.b.o.get());
            W8.k0.e(entryRequestPreConfirmFragment, this.e.get());
            W8.k0.a(entryRequestPreConfirmFragment, this.f.get());
            W8.k0.c(entryRequestPreConfirmFragment, (p069w7.U) this.a.k1.get());
            return entryRequestPreConfirmFragment;
        }

        @Override // dagger.android.a
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void a(EntryRequestPreConfirmFragment entryRequestPreConfirmFragment) {
            d(entryRequestPreConfirmFragment);
        }

        private X(C2186a c2186a, N n, C1696g1 c1696g1, EntryRequestPreConfirmFragment entryRequestPreConfirmFragment) {
            this.c = this;
            this.a = c2186a;
            this.b = n;
            b(c1696g1, entryRequestPreConfirmFragment);
        }
    }

    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class X0 implements InterfaceC1648a7 {
        private final C2186a a;
        private final X0 b;
        private h<androidx.lifecycle.I> c;
        private h<MobileOrderConflictActivity> d;
        private h e;
        private h<androidx.lifecycle.K.b> f;
        private h<MobileOrderConflictScreenStore> g;
        private h<c8.e> h;
        private h<x8.N1> i;

        private void b(C1653b3 c1653b3, MobileOrderConflictActivity mobileOrderConflictActivity) {
            this.c = p015f7.c.c(C1671d3.a(c1653b3, this.a.V));
            this.d = e.a(mobileOrderConflictActivity);
            f fVarB = f.b(2).c(BaseScreenStore.class, this.a.W).c(MobileOrderConflictScreenStore.class, this.c).b();
            this.e = fVarB;
            jp.tokyodisneyresort.portalapp.di.modules.B0 b0A = jp.tokyodisneyresort.portalapp.di.modules.B0.a(fVarB);
            this.f = b0A;
            this.g = p015f7.c.c(C1662c3.a(c1653b3, this.d, b0A));
            c8.f fVarA = c8.f.a(this.a.D1, this.a.z1, this.a.Z0, this.a.I0, this.a.d1, this.a.D0);
            this.h = fVarA;
            this.i = p015f7.c.c(x8.O1.a(fVarA, this.a.I0));
        }

        /* JADX WARN: Multi-variable type inference failed */
        private MobileOrderConflictActivity d(MobileOrderConflictActivity mobileOrderConflictActivity) {
            r0.m(mobileOrderConflictActivity, f());
            r0.f(mobileOrderConflictActivity, this.a.u1());
            r0.a(mobileOrderConflictActivity, (d) this.a.V.get());
            r0.k(mobileOrderConflictActivity, (NewsStoreWrapper) this.a.N0.get());
            r0.i(mobileOrderConflictActivity, (x8.R2) this.a.Q0.get());
            r0.j(mobileOrderConflictActivity, (q) this.a.R0.get());
            r0.d(mobileOrderConflictActivity, (BaseFastPassStoreWrapper) this.a.S0.get());
            r0.b(mobileOrderConflictActivity, (x8.d) this.a.e1.get());
            r0.c(mobileOrderConflictActivity, (q) this.a.f1.get());
            r0.e(mobileOrderConflictActivity, this.a.u1());
            r0.h(mobileOrderConflictActivity, (LocationStoreWrapper) this.a.g1.get());
            r0.l(mobileOrderConflictActivity, (UserStoreWrapper) this.a.h1.get());
            r0.g(mobileOrderConflictActivity, (p069w7.U) this.a.k1.get());
            x9.e.b(mobileOrderConflictActivity, (d) this.a.V.get());
            x9.e.c(mobileOrderConflictActivity, this.g.get());
            x9.e.a(mobileOrderConflictActivity, this.i.get());
            return mobileOrderConflictActivity;
        }

        private Map<Class<? extends androidx.lifecycle.I>, b<androidx.lifecycle.I>> e() {
            return AbstractC1926u.n(BaseScreenStore.class, this.a.W, MobileOrderConflictScreenStore.class, this.c);
        }

        private androidx.lifecycle.K.b f() {
            return jp.tokyodisneyresort.portalapp.di.modules.B0.c(e());
        }

        @Override // dagger.android.a
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void a(MobileOrderConflictActivity mobileOrderConflictActivity) {
            d(mobileOrderConflictActivity);
        }

        private X0(C2186a c2186a, C1653b3 c1653b3, MobileOrderConflictActivity mobileOrderConflictActivity) {
            this.b = this;
            this.a = c2186a;
            b(c1653b3, mobileOrderConflictActivity);
        }
    }

    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class X1 implements InterfaceC1657b7.a {
        private final C2186a a;

        @Override // dagger.android.a.InterfaceC0080a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public InterfaceC1657b7 a(PremierAccessActivity premierAccessActivity) {
            g.b(premierAccessActivity);
            return new Y1(this.a, new C1673d5(), premierAccessActivity);
        }

        private X1(C2186a c2186a) {
            this.a = c2186a;
        }
    }

    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class X2 implements o {
        private final C2186a a;
        private final X2 b;
        private h<ReservationStoreWrapper> c;
        private h<x8.z3> d;
        private h<q<D8.K>> e;

        private void b(C1799r6 c1799r6) {
            this.c = p015f7.c.c(C1826u6.a(c1799r6));
            this.d = p015f7.c.c(C1817t6.a(c1799r6, this.a.D1, this.a.s0));
            this.e = p015f7.c.c(C1808s6.a(c1799r6, this.c));
        }

        /* JADX WARN: Multi-variable type inference failed */
        private jp.tokyodisneyresort.portalapp.ui.reservationdetails.f c(jp.tokyodisneyresort.portalapp.ui.reservationdetails.f fVar) {
            jp.tokyodisneyresort.portalapp.ui.reservationdetails.g.d(fVar, this.c.get());
            jp.tokyodisneyresort.portalapp.ui.reservationdetails.g.b(fVar, this.d.get());
            jp.tokyodisneyresort.portalapp.ui.reservationdetails.g.c(fVar, this.e.get());
            jp.tokyodisneyresort.portalapp.ui.reservationdetails.g.a(fVar, (p069w7.U) this.a.k1.get());
            return fVar;
        }

        @Override // p077y7.o
        public void a(jp.tokyodisneyresort.portalapp.ui.reservationdetails.f fVar) {
            c(fVar);
        }

        private X2(C2186a c2186a, C1799r6 c1799r6) {
            this.b = this;
            this.a = c2186a;
            b(c1799r6);
        }
    }

    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class Y implements InterfaceC1759n1.a {
        private final C2186a a;
        private final N b;

        @Override // dagger.android.a.InterfaceC0080a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public InterfaceC1759n1 a(EntryRequestSelectFragment entryRequestSelectFragment) {
            g.b(entryRequestSelectFragment);
            return new Z(this.a, this.b, entryRequestSelectFragment);
        }

        private Y(C2186a c2186a, N n) {
            this.a = c2186a;
            this.b = n;
        }
    }

    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class Y0 implements Q6.a {
        private final C2186a a;

        @Override // dagger.android.a.InterfaceC0080a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Q6 a(MobileOrderTicketSelectActivity mobileOrderTicketSelectActivity) {
            g.b(mobileOrderTicketSelectActivity);
            return new Z0(this.a, new C1716i3(), mobileOrderTicketSelectActivity);
        }

        private Y0(C2186a c2186a) {
            this.a = c2186a;
        }
    }

    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class Y1 implements InterfaceC1657b7 {
        private p015f7.h<z8.b> A;
        private p015f7.h<ContentTimeSelectScreenShareStore> B;
        private final C2186a a;
        private final Y1 b;
        private p015f7.h<w8.d> c;
        private p015f7.h<androidx.lifecycle.I> d;
        private p015f7.h<InterfaceC1772o5.a> e;
        private p015f7.h<InterfaceC1736k5.a> f;
        private p015f7.h<InterfaceC1727j5.a> g;
        private p015f7.h<InterfaceC1781p5.a> h;
        private p015f7.h<InterfaceC1682e5.a> i;
        private p015f7.h<InterfaceC1709h5.a> j;
        private p015f7.h<InterfaceC1691f5.a> k;
        private p015f7.h<InterfaceC1718i5.a> l;
        private p015f7.h<InterfaceC1763n5.a> m;
        private p015f7.h<InterfaceC1700g5.a> n;
        private p015f7.h<InterfaceC1754m5.a> o;
        private p015f7.h<InterfaceC1745l5.a> p;
        private p015f7.h<c8.e> q;
        private p015f7.h<x8.o3> r;
        private p015f7.h<PremierAccessActivity> s;
        private p015f7.h t;
        private p015f7.h<androidx.lifecycle.K.b> u;
        private p015f7.h<PremierAccessScreenStore> v;
        private p015f7.h<TicketSelectScreenStore> w;
        private p015f7.h<y8.b> x;
        private p015f7.h<FacilitySelectScreenStore> y;
        private p015f7.h<FacilityDetailScreenStore> z;

        /* JADX INFO: compiled from: DaggerApplicationComponent.java */
        class a implements p015f7.h<InterfaceC1700g5.a> {
            a() {
            }

            @Override // p042o7.b
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public InterfaceC1700g5.a get() {
                return new C2270n2(Y1.this.a, Y1.this.b);
            }
        }

        /* JADX INFO: compiled from: DaggerApplicationComponent.java */
        class b implements p015f7.h<InterfaceC1754m5.a> {
            b() {
            }

            @Override // p042o7.b
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public InterfaceC1754m5.a get() {
                return new C2278p2(Y1.this.a, Y1.this.b);
            }
        }

        /* JADX INFO: renamed from: y7.c$Y1$c, reason: collision with other inner class name */
        /* JADX INFO: compiled from: DaggerApplicationComponent.java */
        class C0129c implements p015f7.h<InterfaceC1745l5.a> {
            C0129c() {
            }

            @Override // p042o7.b
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public InterfaceC1745l5.a get() {
                return new C2260l2(Y1.this.a, Y1.this.b);
            }
        }

        /* JADX INFO: compiled from: DaggerApplicationComponent.java */
        class d implements p015f7.h<InterfaceC1772o5.a> {
            d() {
            }

            @Override // p042o7.b
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public InterfaceC1772o5.a get() {
                return new C2294t2(Y1.this.a, Y1.this.b);
            }
        }

        /* JADX INFO: compiled from: DaggerApplicationComponent.java */
        class e implements p015f7.h<InterfaceC1736k5.a> {
            e() {
            }

            @Override // p042o7.b
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public InterfaceC1736k5.a get() {
                return new C2240h2(Y1.this.a, Y1.this.b);
            }
        }

        /* JADX INFO: compiled from: DaggerApplicationComponent.java */
        class f implements p015f7.h<InterfaceC1727j5.a> {
            f() {
            }

            @Override // p042o7.b
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public InterfaceC1727j5.a get() {
                return new C2230f2(Y1.this.a, Y1.this.b);
            }
        }

        /* JADX INFO: compiled from: DaggerApplicationComponent.java */
        class g implements p015f7.h<InterfaceC1781p5.a> {
            g() {
            }

            @Override // p042o7.b
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public InterfaceC1781p5.a get() {
                return new C2302v2(Y1.this.a, Y1.this.b);
            }
        }

        /* JADX INFO: compiled from: DaggerApplicationComponent.java */
        class h implements p015f7.h<InterfaceC1682e5.a> {
            h() {
            }

            @Override // p042o7.b
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public InterfaceC1682e5.a get() {
                return new C2250j2(Y1.this.a, Y1.this.b);
            }
        }

        /* JADX INFO: compiled from: DaggerApplicationComponent.java */
        class i implements p015f7.h<InterfaceC1709h5.a> {
            i() {
            }

            @Override // p042o7.b
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public InterfaceC1709h5.a get() {
                return new C2211b2(Y1.this.a, Y1.this.b);
            }
        }

        /* JADX INFO: compiled from: DaggerApplicationComponent.java */
        class j implements p015f7.h<InterfaceC1691f5.a> {
            j() {
            }

            @Override // p042o7.b
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public InterfaceC1691f5.a get() {
                return new Z1(Y1.this.a, Y1.this.b);
            }
        }

        /* JADX INFO: compiled from: DaggerApplicationComponent.java */
        class k implements p015f7.h<InterfaceC1718i5.a> {
            k() {
            }

            @Override // p042o7.b
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public InterfaceC1718i5.a get() {
                return new C2220d2(Y1.this.a, Y1.this.b);
            }
        }

        /* JADX INFO: compiled from: DaggerApplicationComponent.java */
        class l implements p015f7.h<InterfaceC1763n5.a> {
            l() {
            }

            @Override // p042o7.b
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public InterfaceC1763n5.a get() {
                return new C2286r2(Y1.this.a, Y1.this.b);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public DispatchingAndroidInjector<Object> n() {
            return dagger.android.b.a(s(), AbstractC1926u.l());
        }

        private void o(C1673d5 c1673d5, PremierAccessActivity premierAccessActivity) {
            p015f7.h<w8.d> hVarC = p015f7.c.c(C1807s5.a(c1673d5));
            this.c = hVarC;
            this.d = p015f7.c.c(C1843w5.a(c1673d5, hVarC));
            this.e = new d();
            this.f = new e();
            this.g = new f();
            this.h = new g();
            this.i = new h();
            this.j = new i();
            this.k = new j();
            this.l = new k();
            this.m = new l();
            this.n = new a();
            this.o = new b();
            this.p = new C0129c();
            this.q = c8.f.a(this.a.D1, this.a.z1, this.a.Z0, this.a.I0, this.a.d1, this.a.D0);
            this.r = p015f7.c.c(x8.p3.a(this.a.Z0, this.a.d1, this.a.z1, this.a.I0, this.a.L1, this.a.n2, this.a.D0, this.q, this.a.f2, this.a.v0));
            this.s = p015f7.e.a(premierAccessActivity);
            p015f7.f fVarB = p015f7.f.b(2).c(BaseScreenStore.class, this.a.W).c(PremierAccessScreenStore.class, this.d).b();
            this.t = fVarB;
            jp.tokyodisneyresort.portalapp.di.modules.B0 b0A = jp.tokyodisneyresort.portalapp.di.modules.B0.a(fVarB);
            this.u = b0A;
            p015f7.h<PremierAccessScreenStore> hVarC2 = p015f7.c.c(C1834v5.a(c1673d5, this.s, b0A));
            this.v = hVarC2;
            this.w = p015f7.c.c(C1861y5.a(c1673d5, hVarC2));
            this.x = p015f7.c.c(C1852x5.a(c1673d5, this.r));
            this.y = p015f7.c.c(C1825u5.a(c1673d5, this.v));
            this.z = p015f7.c.c(C1816t5.a(c1673d5, this.v));
            this.A = p015f7.c.c(C1790q5.a(c1673d5, this.r));
        }

        private void p(C1673d5 c1673d5, PremierAccessActivity premierAccessActivity) {
            this.B = p015f7.c.c(C1798r5.a(c1673d5, this.v));
        }

        /* JADX WARN: Multi-variable type inference failed */
        private PremierAccessActivity r(PremierAccessActivity premierAccessActivity) {
            r0.m(premierAccessActivity, u());
            r0.f(premierAccessActivity, this.a.u1());
            r0.a(premierAccessActivity, (w8.d) this.a.V.get());
            r0.k(premierAccessActivity, (NewsStoreWrapper) this.a.N0.get());
            r0.i(premierAccessActivity, (x8.R2) this.a.Q0.get());
            r0.j(premierAccessActivity, (q) this.a.R0.get());
            r0.d(premierAccessActivity, (BaseFastPassStoreWrapper) this.a.S0.get());
            r0.b(premierAccessActivity, (x8.d) this.a.e1.get());
            r0.c(premierAccessActivity, (q) this.a.f1.get());
            r0.e(premierAccessActivity, this.a.u1());
            r0.h(premierAccessActivity, (LocationStoreWrapper) this.a.g1.get());
            r0.l(premierAccessActivity, (UserStoreWrapper) this.a.h1.get());
            r0.g(premierAccessActivity, (p069w7.U) this.a.k1.get());
            ia.e.b(premierAccessActivity, n());
            ia.e.c(premierAccessActivity, this.c.get());
            ia.e.a(premierAccessActivity, this.r.get());
            ia.e.d(premierAccessActivity, this.v.get());
            return premierAccessActivity;
        }

        private Map<Class<?>, p042o7.b<dagger.android.a.InterfaceC0080a<?>>> s() {
            return AbstractC1926u.b(57).f(DebugSettingsActivity.class, this.a.c).f(MainActivity.class, this.a.d).f(LoginActivity.class, this.a.e).f(LoginOneIDActivity.class, this.a.f).f(AvatarSelectActivity.class, this.a.g).f(TicketDetailActivity.class, this.a.h).f(ParkInformationActivity.class, this.a.i).f(NewsListActivity.class, this.a.j).f(PhotoKeyActivity.class, this.a.k).f(PhotoActivity.class, this.a.l).f(PhotoMapActivity.class, this.a.m).f(TicketQRScanActivity.class, this.a.n).f(EntryRequestActivity.class, this.a.o).f(EntryRequestInfoActivity.class, this.a.p).f(RefactoredFastPassActivity.class, this.a.q).f(PriorityPassActivity.class, this.a.r).f(OnlineCheckInActivity.class, this.a.s).f(PushLoadingActivity.class, this.a.t).f(DetailActivity.class, this.a.u).f(DetailMapActivity.class, this.a.v).f(FacilityDetailActivity.class, this.a.w).f(ExperienceShareActivity.class, this.a.x).f(FutureMultiAssignActivity.class, this.a.y).f(TpsTicketSelectActivity.class, this.a.z).f(NicknameChangeActivity.class, this.a.A).f(NewsDetailActivity.class, this.a.B).f(TpsWebViewActivity.class, this.a.C).f(Tvc2WebViewActivity.class, this.a.D).f(UserSettingsActivity.class, this.a.E).f(M8.b.class, this.a.F).f(PurchaseHistoryActivity.class, this.a.G).f(PremierAccessActivity.class, this.a.H).f(RecommendFoodsDetailActivity.class, this.a.I).f(MobileOrderWebViewActivity.class, this.a.J).f(MobileOrderConflictActivity.class, this.a.K).f(MobileOrderTicketSelectActivity.class, this.a.L).f(MessageDetailActivity.class, this.a.M).f(MessageListActivity.class, this.a.N).f(FunderfulQRScanActivity.class, this.a.O).f(SpotLightDetailActivity.class, this.a.P).f(UseDateSelectActivity.class, this.a.Q).f(NotificationSettingsActivity.class, this.a.R).f(BrazeRoutingActivity.class, this.a.S).f(GoodsBarcodeScanActivity.class, this.a.T).f(JoinGroupIdActivity.class, this.a.U).f(PremierAccessTicketSelectFragment.class, this.e).f(PremierAccessFacilitySelectFragment.class, this.f).f(PremierAccessFacilityDetailFragment.class, this.g).f(PremierAccessTimeSelectFragment.class, this.h).f(PremierAccessPurchaseAgreementFragment.class, this.i).f(PremierAccessConfirmFragment.class, this.j).f(PremierAccessAuthorizeFragment.class, this.k).f(PremierAccessConflictFragment.class, this.l).f(PremierAccessTicketConfirmFragment.class, this.m).f(PremierAccessSelectChildSeatFragment.class, this.n).f(PremierAccessSelectDurationFragment.class, this.o).f(PremierAccessSelectAreaFragment.class, this.p).a();
        }

        private Map<Class<? extends androidx.lifecycle.I>, p042o7.b<androidx.lifecycle.I>> t() {
            return AbstractC1926u.n(BaseScreenStore.class, this.a.W, PremierAccessScreenStore.class, this.d);
        }

        private androidx.lifecycle.K.b u() {
            return jp.tokyodisneyresort.portalapp.di.modules.B0.c(t());
        }

        @Override // dagger.android.a
        /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
        public void a(PremierAccessActivity premierAccessActivity) {
            r(premierAccessActivity);
        }

        private Y1(C2186a c2186a, C1673d5 c1673d5, PremierAccessActivity premierAccessActivity) {
            this.b = this;
            this.a = c2186a;
            o(c1673d5, premierAccessActivity);
            p(c1673d5, premierAccessActivity);
        }
    }

    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class Y2 implements jp.tokyodisneyresort.portalapp.di.modules.F1.a {
        private final C2186a a;
        private final C2276p0 b;

        @Override // dagger.android.a.InterfaceC0080a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public jp.tokyodisneyresort.portalapp.di.modules.F1 a(RestaurantDetailFragment restaurantDetailFragment) {
            g.b(restaurantDetailFragment);
            return new Z2(this.a, this.b, restaurantDetailFragment);
        }

        private Y2(C2186a c2186a, C2276p0 c2276p0) {
            this.a = c2186a;
            this.b = c2276p0;
        }
    }

    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class Z implements InterfaceC1759n1 {
        private final C2186a a;
        private final N b;
        private final Z c;

        /* JADX WARN: Multi-variable type inference failed */
        private EntryRequestSelectFragment c(EntryRequestSelectFragment entryRequestSelectFragment) {
            p012e7.c.a(entryRequestSelectFragment, this.b.g());
            z0.b(entryRequestSelectFragment, (d) this.a.V.get());
            z0.d(entryRequestSelectFragment, (EntryRequestScreenStore) this.b.o.get());
            z0.a(entryRequestSelectFragment, (x8.P) this.b.l.get());
            z0.c(entryRequestSelectFragment, (p069w7.U) this.a.k1.get());
            return entryRequestSelectFragment;
        }

        @Override // dagger.android.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(EntryRequestSelectFragment entryRequestSelectFragment) {
            c(entryRequestSelectFragment);
        }

        private Z(C2186a c2186a, N n, EntryRequestSelectFragment entryRequestSelectFragment) {
            this.c = this;
            this.a = c2186a;
            this.b = n;
        }
    }

    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class Z0 implements Q6 {
        private final C2186a a;
        private final Z0 b;
        private h<androidx.lifecycle.I> c;
        private h<InterfaceC1725j3.a> d;
        private h<x8.Q1> e;
        private h<MobileOrderTicketSelectActivity> f;
        private h g;
        private h<androidx.lifecycle.K.b> h;
        private h<MobileOrderTicketSelectScreenStore> i;
        private h<TicketSelectScreenStore> j;
        private h<y8.b> k;

        /* JADX INFO: compiled from: DaggerApplicationComponent.java */
        class a implements h<InterfaceC1725j3.a> {
            a() {
            }

            @Override // p042o7.b
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public InterfaceC1725j3.a get() {
                return new C2205a1(Z0.this.a, Z0.this.b);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public DispatchingAndroidInjector<Object> g() {
            return dagger.android.b.a(k(), AbstractC1926u.l());
        }

        private void h(C1716i3 c1716i3, MobileOrderTicketSelectActivity mobileOrderTicketSelectActivity) {
            this.c = p015f7.c.c(C1743l3.a(c1716i3, this.a.V));
            this.d = new a();
            this.e = p015f7.c.c(x8.R1.a(this.a.Z0, this.a.d1, this.a.z1, this.a.I0, this.a.L1, this.a.n2, this.a.D0));
            this.f = e.a(mobileOrderTicketSelectActivity);
            f fVarB = f.b(2).c(BaseScreenStore.class, this.a.W).c(MobileOrderTicketSelectScreenStore.class, this.c).b();
            this.g = fVarB;
            jp.tokyodisneyresort.portalapp.di.modules.B0 b0A = jp.tokyodisneyresort.portalapp.di.modules.B0.a(fVarB);
            this.h = b0A;
            h<MobileOrderTicketSelectScreenStore> hVarC = p015f7.c.c(C1734k3.a(c1716i3, this.f, b0A));
            this.i = hVarC;
            this.j = p015f7.c.c(C1761n3.a(c1716i3, hVarC));
            this.k = p015f7.c.c(C1752m3.a(c1716i3, this.e));
        }

        /* JADX WARN: Multi-variable type inference failed */
        private MobileOrderTicketSelectActivity j(MobileOrderTicketSelectActivity mobileOrderTicketSelectActivity) {
            r0.m(mobileOrderTicketSelectActivity, m());
            r0.f(mobileOrderTicketSelectActivity, this.a.u1());
            r0.a(mobileOrderTicketSelectActivity, (d) this.a.V.get());
            r0.k(mobileOrderTicketSelectActivity, (NewsStoreWrapper) this.a.N0.get());
            r0.i(mobileOrderTicketSelectActivity, (x8.R2) this.a.Q0.get());
            r0.j(mobileOrderTicketSelectActivity, (q) this.a.R0.get());
            r0.d(mobileOrderTicketSelectActivity, (BaseFastPassStoreWrapper) this.a.S0.get());
            r0.b(mobileOrderTicketSelectActivity, (x8.d) this.a.e1.get());
            r0.c(mobileOrderTicketSelectActivity, (q) this.a.f1.get());
            r0.e(mobileOrderTicketSelectActivity, this.a.u1());
            r0.h(mobileOrderTicketSelectActivity, (LocationStoreWrapper) this.a.g1.get());
            r0.l(mobileOrderTicketSelectActivity, (UserStoreWrapper) this.a.h1.get());
            r0.g(mobileOrderTicketSelectActivity, (p069w7.U) this.a.k1.get());
            x9.i.b(mobileOrderTicketSelectActivity, g());
            x9.i.a(mobileOrderTicketSelectActivity, this.e.get());
            x9.i.c(mobileOrderTicketSelectActivity, (d) this.a.V.get());
            return mobileOrderTicketSelectActivity;
        }

        private Map<Class<?>, b<dagger.android.a.InterfaceC0080a<?>>> k() {
            return AbstractC1926u.b(46).f(DebugSettingsActivity.class, this.a.c).f(MainActivity.class, this.a.d).f(LoginActivity.class, this.a.e).f(LoginOneIDActivity.class, this.a.f).f(AvatarSelectActivity.class, this.a.g).f(TicketDetailActivity.class, this.a.h).f(ParkInformationActivity.class, this.a.i).f(NewsListActivity.class, this.a.j).f(PhotoKeyActivity.class, this.a.k).f(PhotoActivity.class, this.a.l).f(PhotoMapActivity.class, this.a.m).f(TicketQRScanActivity.class, this.a.n).f(EntryRequestActivity.class, this.a.o).f(EntryRequestInfoActivity.class, this.a.p).f(RefactoredFastPassActivity.class, this.a.q).f(PriorityPassActivity.class, this.a.r).f(OnlineCheckInActivity.class, this.a.s).f(PushLoadingActivity.class, this.a.t).f(DetailActivity.class, this.a.u).f(DetailMapActivity.class, this.a.v).f(FacilityDetailActivity.class, this.a.w).f(ExperienceShareActivity.class, this.a.x).f(FutureMultiAssignActivity.class, this.a.y).f(TpsTicketSelectActivity.class, this.a.z).f(NicknameChangeActivity.class, this.a.A).f(NewsDetailActivity.class, this.a.B).f(TpsWebViewActivity.class, this.a.C).f(Tvc2WebViewActivity.class, this.a.D).f(UserSettingsActivity.class, this.a.E).f(M8.b.class, this.a.F).f(PurchaseHistoryActivity.class, this.a.G).f(PremierAccessActivity.class, this.a.H).f(RecommendFoodsDetailActivity.class, this.a.I).f(MobileOrderWebViewActivity.class, this.a.J).f(MobileOrderConflictActivity.class, this.a.K).f(MobileOrderTicketSelectActivity.class, this.a.L).f(MessageDetailActivity.class, this.a.M).f(MessageListActivity.class, this.a.N).f(FunderfulQRScanActivity.class, this.a.O).f(SpotLightDetailActivity.class, this.a.P).f(UseDateSelectActivity.class, this.a.Q).f(NotificationSettingsActivity.class, this.a.R).f(BrazeRoutingActivity.class, this.a.S).f(GoodsBarcodeScanActivity.class, this.a.T).f(JoinGroupIdActivity.class, this.a.U).f(x9.q.class, this.d).a();
        }

        private Map<Class<? extends androidx.lifecycle.I>, b<androidx.lifecycle.I>> l() {
            return AbstractC1926u.n(BaseScreenStore.class, this.a.W, MobileOrderTicketSelectScreenStore.class, this.c);
        }

        private androidx.lifecycle.K.b m() {
            return jp.tokyodisneyresort.portalapp.di.modules.B0.c(l());
        }

        @Override // dagger.android.a
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public void a(MobileOrderTicketSelectActivity mobileOrderTicketSelectActivity) {
            j(mobileOrderTicketSelectActivity);
        }

        private Z0(C2186a c2186a, C1716i3 c1716i3, MobileOrderTicketSelectActivity mobileOrderTicketSelectActivity) {
            this.b = this;
            this.a = c2186a;
            h(c1716i3, mobileOrderTicketSelectActivity);
        }
    }

    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class Z1 implements InterfaceC1691f5.a {
        private final C2186a a;
        private final Y1 b;

        @Override // dagger.android.a.InterfaceC0080a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public InterfaceC1691f5 a(PremierAccessAuthorizeFragment premierAccessAuthorizeFragment) {
            g.b(premierAccessAuthorizeFragment);
            return new C2206a2(this.a, this.b, premierAccessAuthorizeFragment);
        }

        private Z1(C2186a c2186a, Y1 y1) {
            this.a = c2186a;
            this.b = y1;
        }
    }

    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class Z2 implements jp.tokyodisneyresort.portalapp.di.modules.F1 {
        private final C2186a a;
        private final C2276p0 b;
        private final Z2 c;

        private RestaurantDetailFragment c(RestaurantDetailFragment restaurantDetailFragment) {
            p012e7.c.a(restaurantDetailFragment, this.b.g());
            u.a(restaurantDetailFragment, (d) this.a.V.get());
            u.c(restaurantDetailFragment, (FacilityDetailCommonScreenStore) this.b.n.get());
            u.b(restaurantDetailFragment, (x8.W) this.b.o.get());
            return restaurantDetailFragment;
        }

        @Override // dagger.android.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(RestaurantDetailFragment restaurantDetailFragment) {
            c(restaurantDetailFragment);
        }

        private Z2(C2186a c2186a, C2276p0 c2276p0, RestaurantDetailFragment restaurantDetailFragment) {
            this.c = this;
            this.a = c2186a;
            this.b = c2276p0;
        }
    }

    /* JADX INFO: renamed from: y7.c$a, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class C2186a implements a {
        private h<U6.a> A;
        private h<RadioNodeService> A0;
        private h<UserService> A1;
        private h<m8.a> A2;
        private h<S6.a> B;
        private h<j8.c> B0;
        private h<t8.f> B1;
        private h<InterfaceC1738k7.a> C;
        private h<CtokenMobileOrderService> C0;
        private h<ReservationService> C1;
        private h<InterfaceC1747l7.a> D;
        private h<b8.f> D0;
        private h<n8.e> D1;
        private h<InterfaceC1765n7.a> E;
        private h<FacilityService> E0;
        private h<CtokenShowEntryPrepareService> E1;
        private h<A6.a> F;
        private h<Retrofit> F0;
        private h<CtokenShowEntryRequestService> F1;
        private h<InterfaceC1675d7.a> G;
        private h<FacilitiesService> G0;
        private h<CtokenShowEntryUnprepareService> G1;
        private h<InterfaceC1657b7.a> H;
        private h<ETagFacilityService> H0;
        private h<CtokenEntryRequestFacilitiesService> H1;
        private h<InterfaceC1693f7.a> I;
        private h<T7.f> I0;
        private h<R7.e> I1;
        private h<R6.a> J;
        private h<OnlinePhotoService> J0;
        private h<DeviceTokenService> J1;
        private h<InterfaceC1648a7.a> K;
        private h<CtokenOnlinePhotoService> K0;
        private h<V7.a> K1;
        private h<Q6.a> L;
        private h<EtagOnlinePhotoService> L0;
        private h<q8.a> L1;
        private h<O6.a> M;
        private h<OnlinePhotoLogic> M0;
        private h<ExperienceShareService> M1;
        private h<P6.a> N;
        private h<NewsStoreWrapper> N0;
        private h<AuthorizationExperienceShareService> N1;
        private h<J6.a> O;
        private h<NewsService> O0;
        private h<S7.b> O1;
        private h<InterfaceC1702g7.a> P;
        private h<d8.i> P0;
        private h<o4> P1;
        private h<InterfaceC1756m7.a> Q;
        private h<x8.R2> Q0;
        private h<q<D8.O>> Q1;
        private h<V6.a> R;
        private h<q<D8.C>> R0;
        private h<UrlService> R1;
        private h<InterfaceC1871z6.a> S;
        private h<BaseFastPassStoreWrapper> S0;
        private h<s8.d> S1;
        private h<L6.a> T;
        private h<CtokenFastPassService> T0;
        private h<Retrofit> T1;
        private h<M6.a> U;
        private h<p047q6.e> U0;
        private h<AppVersionService> U1;
        private h<d> V;
        private h<Retrofit> V0;
        private h<K7.b> V1;
        private h<androidx.lifecycle.I> W;
        private h<CtokenStandbyPassService> W0;
        private h<Retrofit> W1;
        private h<p047q6.e> X;
        private h<StandbyPassAttractionService> X0;
        private h<VideoDownloadService> X1;
        private h<Application> Y;
        private h<CtokenStandbyPassAttractionService> Y0;
        private h<u8.b> Y1;
        private h<Context> Z;
        private h<U7.l> Z0;
        private h<AvatarService> Z1;
        private h<Retrofit> a0;
        private h<CtokenPremierAccessService> a1;
        private h<CtokenAvatarService> a2;
        private final C2186a b;
        private h<GuestsService> b0;
        private h<Retrofit> b1;
        private h<L7.b> b2;
        private h<B6.a> c;
        private h<Retrofit> c0;
        private h<AuthorizationCtokenPremierAccessService> c1;
        private h<PaymentService> c2;
        private h<InterfaceC1844w6.a> d;
        private h<LoginService> d0;
        private h<h8.k> d1;
        private h<Retrofit> d2;
        private h<InterfaceC1835v6.a> e;
        private h<Retrofit> e0;
        private h<x8.d> e1;
        private h<VeriTransService> e2;
        private h<N6.a> f;
        private h<AuthorizationLoginService> f0;
        private h<q<D8.a>> f1;
        private h<N7.a> f2;
        private h<InterfaceC1862y6.a> g;
        private h<Retrofit> g0;
        private h<LocationStoreWrapper> g1;
        private h<Retrofit> g2;
        private h<InterfaceC1711h7.a> h;
        private h<DeviceRegisterService> h0;
        private h<UserStoreWrapper> h1;
        private h<SimpleService> h2;
        private h<InterfaceC1853x6.a> i;
        private h<Z7.e> i0;
        private h<Y7.b> i1;
        private h<f8.l> i2;
        private h<T6.a> j;
        private h<Retrofit> j0;
        private h<Xa.a> j1;
        private h<f8.j> j2;
        private h<Y6.a> k;
        private h<OnlineCheckInService> k0;
        private h<p069w7.U> k1;
        private h<M7.b> k2;
        private h<X6.a> l;
        private h<Retrofit> l0;
        private h<Retrofit> l1;
        private h<a8.c> l2;
        private h<Z6.a> m;
        private h<LastModifiedOnlineCheckInService> m0;
        private h<MapImageService> m1;
        private h<CtokenPriorityPassService> m2;
        private h<InterfaceC1720i7.a> n;
        private h<Retrofit> n0;
        private h<FilterStoreWrapper> n1;
        private h<i8.h> n2;
        private h<E6.a> o;
        private h<ETagOnlineCheckInService> o0;
        private h<x8.D0> o1;
        private h<E8.b> o2;
        private h<F6.a> p;
        private h<Retrofit> p0;
        private h<q<D8.o>> p1;
        private h<x8.X2> p2;
        private h<I6.a> q;
        private h<AuthorizationOnlineCheckInService> q0;
        private h<ParkInfoService> q1;
        private h<FutureMultiAssignService> q2;
        private h<InterfaceC1666c7.a> r;
        private h<ClientAnalyticsService> r0;
        private h<g8.f> r1;
        private h<W7.b> r2;
        private h<W6.a> s;
        private h<e8.n> s0;
        private h<s1> s1;
        private h<TpsTokenService> s2;
        private h<InterfaceC1684e7.a> t;
        private h<Retrofit> t0;
        private h<q<D8.u>> t1;
        private h<s8.a> t2;
        private h<C6.a> u;
        private h<ApplicationService> u0;
        private h<TicketService> u1;
        private h<x8.r3> u2;
        private h<D6.a> v;
        private h<J7.c> v0;
        private h<CtokenTicketService> v1;
        private h<d8.b> v2;
        private h<H6.a> w;
        private h<SpotlightService> w0;
        private h<Retrofit> w1;
        private h<x8.B3> w2;
        private h<G6.a> x;
        private h<o8.b> x0;
        private h<CtokenIfNeedTicketService> x1;
        private h<x8.g> x2;
        private h<K6.a> y;
        private h<RecommendFoodsService> y0;
        private h<AuthorizationTicketService> y1;
        private h<x8.H0> y2;
        private h<InterfaceC1729j7.a> z;
        private h<l8.b> z0;
        private h<p8.q> z1;
        private h<RecommendGoodsService> z2;

        /* JADX INFO: renamed from: y7.c$a$A */
        /* JADX INFO: compiled from: DaggerApplicationComponent.java */
        class A implements h<R6.a> {
            A() {
            }

            @Override // p042o7.b
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public R6.a get() {
                return new C2214c1(C2186a.this.b);
            }
        }

        /* JADX INFO: renamed from: y7.c$a$B */
        /* JADX INFO: compiled from: DaggerApplicationComponent.java */
        class B implements h<InterfaceC1648a7.a> {
            B() {
            }

            @Override // p042o7.b
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public InterfaceC1648a7.a get() {
                return new W0(C2186a.this.b);
            }
        }

        /* JADX INFO: renamed from: y7.c$a$C */
        /* JADX INFO: compiled from: DaggerApplicationComponent.java */
        class C implements h<Q6.a> {
            C() {
            }

            @Override // p042o7.b
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Q6.a get() {
                return new Y0(C2186a.this.b);
            }
        }

        /* JADX INFO: renamed from: y7.c$a$D */
        /* JADX INFO: compiled from: DaggerApplicationComponent.java */
        class D implements h<O6.a> {
            D() {
            }

            @Override // p042o7.b
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public O6.a get() {
                return new Q0(C2186a.this.b);
            }
        }

        /* JADX INFO: renamed from: y7.c$a$E */
        /* JADX INFO: compiled from: DaggerApplicationComponent.java */
        class E implements h<P6.a> {
            E() {
            }

            @Override // p042o7.b
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public P6.a get() {
                return new S0(C2186a.this.b);
            }
        }

        /* JADX INFO: renamed from: y7.c$a$F */
        /* JADX INFO: compiled from: DaggerApplicationComponent.java */
        class F implements h<J6.a> {
            F() {
            }

            @Override // p042o7.b
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public J6.a get() {
                return new C2296u0(C2186a.this.b);
            }
        }

        /* JADX INFO: renamed from: y7.c$a$G */
        /* JADX INFO: compiled from: DaggerApplicationComponent.java */
        class G implements h<InterfaceC1835v6.a> {
            G() {
            }

            @Override // p042o7.b
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public InterfaceC1835v6.a get() {
                return new J0(C2186a.this.b);
            }
        }

        /* JADX INFO: renamed from: y7.c$a$H */
        /* JADX INFO: compiled from: DaggerApplicationComponent.java */
        class H implements h<InterfaceC1702g7.a> {
            H() {
            }

            @Override // p042o7.b
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public InterfaceC1702g7.a get() {
                return new C2256k3(C2186a.this.b);
            }
        }

        /* JADX INFO: renamed from: y7.c$a$I */
        /* JADX INFO: compiled from: DaggerApplicationComponent.java */
        class I implements h<InterfaceC1756m7.a> {
            I() {
            }

            @Override // p042o7.b
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public InterfaceC1756m7.a get() {
                return new I3(C2186a.this.b);
            }
        }

        /* JADX INFO: renamed from: y7.c$a$J */
        /* JADX INFO: compiled from: DaggerApplicationComponent.java */
        class J implements h<V6.a> {
            J() {
            }

            @Override // p042o7.b
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public V6.a get() {
                return new C2259l1(C2186a.this.b);
            }
        }

        /* JADX INFO: renamed from: y7.c$a$K */
        /* JADX INFO: compiled from: DaggerApplicationComponent.java */
        class K implements h<InterfaceC1871z6.a> {
            K() {
            }

            @Override // p042o7.b
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public InterfaceC1871z6.a get() {
                return new C2267n(C2186a.this.b);
            }
        }

        /* JADX INFO: renamed from: y7.c$a$L */
        /* JADX INFO: compiled from: DaggerApplicationComponent.java */
        class L implements h<L6.a> {
            L() {
            }

            @Override // p042o7.b
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public L6.a get() {
                return new C2312y0(C2186a.this.b);
            }
        }

        /* JADX INFO: renamed from: y7.c$a$M */
        /* JADX INFO: compiled from: DaggerApplicationComponent.java */
        class M implements h<M6.a> {
            M() {
            }

            @Override // p042o7.b
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public M6.a get() {
                return new E0(C2186a.this.b);
            }
        }

        /* JADX INFO: renamed from: y7.c$a$N */
        /* JADX INFO: compiled from: DaggerApplicationComponent.java */
        class N implements h<N6.a> {
            N() {
            }

            @Override // p042o7.b
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public N6.a get() {
                return new L0(C2186a.this.b);
            }
        }

        /* JADX INFO: renamed from: y7.c$a$O */
        /* JADX INFO: compiled from: DaggerApplicationComponent.java */
        class O implements h<InterfaceC1862y6.a> {
            O() {
            }

            @Override // p042o7.b
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public InterfaceC1862y6.a get() {
                return new C2247j(C2186a.this.b);
            }
        }

        /* JADX INFO: renamed from: y7.c$a$P */
        /* JADX INFO: compiled from: DaggerApplicationComponent.java */
        class P implements h<InterfaceC1711h7.a> {
            P() {
            }

            @Override // p042o7.b
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public InterfaceC1711h7.a get() {
                return new u3(C2186a.this.b);
            }
        }

        /* JADX INFO: renamed from: y7.c$a$Q */
        /* JADX INFO: compiled from: DaggerApplicationComponent.java */
        class Q implements h<InterfaceC1853x6.a> {
            Q() {
            }

            @Override // p042o7.b
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public InterfaceC1853x6.a get() {
                return new E1(C2186a.this.b);
            }
        }

        /* JADX INFO: renamed from: y7.c$a$R */
        /* JADX INFO: compiled from: DaggerApplicationComponent.java */
        class R implements h<T6.a> {
            R() {
            }

            @Override // p042o7.b
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public T6.a get() {
                return new C2239h1(C2186a.this.b);
            }
        }

        /* JADX INFO: renamed from: y7.c$a$S */
        /* JADX INFO: compiled from: DaggerApplicationComponent.java */
        class S implements h<Y6.a> {
            S() {
            }

            @Override // p042o7.b
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Y6.a get() {
                return new K1(C2186a.this.b);
            }
        }

        /* JADX INFO: renamed from: y7.c$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: DaggerApplicationComponent.java */
        class C0130a implements h<X6.a> {
            C0130a() {
            }

            @Override // p042o7.b
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public X6.a get() {
                return new I1(C2186a.this.b);
            }
        }

        /* JADX INFO: renamed from: y7.c$a$b, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: DaggerApplicationComponent.java */
        class C2187b implements h<Z6.a> {
            C2187b() {
            }

            @Override // p042o7.b
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Z6.a get() {
                return new O1(C2186a.this.b);
            }
        }

        /* JADX INFO: renamed from: y7.c$a$c, reason: collision with other inner class name */
        /* JADX INFO: compiled from: DaggerApplicationComponent.java */
        class C0131c implements h<InterfaceC1720i7.a> {
            C0131c() {
            }

            @Override // p042o7.b
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public InterfaceC1720i7.a get() {
                return new w3(C2186a.this.b);
            }
        }

        /* JADX INFO: renamed from: y7.c$a$d, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: DaggerApplicationComponent.java */
        class C2188d implements h<E6.a> {
            C2188d() {
            }

            @Override // p042o7.b
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public E6.a get() {
                return new M(C2186a.this.b);
            }
        }

        /* JADX INFO: renamed from: y7.c$a$e, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: DaggerApplicationComponent.java */
        class C2189e implements h<F6.a> {
            C2189e() {
            }

            @Override // p042o7.b
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public F6.a get() {
                return new U(C2186a.this.b);
            }
        }

        /* JADX INFO: renamed from: y7.c$a$f, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: DaggerApplicationComponent.java */
        class C2190f implements h<I6.a> {
            C2190f() {
            }

            @Override // p042o7.b
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public I6.a get() {
                return new P2(C2186a.this.b);
            }
        }

        /* JADX INFO: renamed from: y7.c$a$g, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: DaggerApplicationComponent.java */
        class C2191g implements h<InterfaceC1666c7.a> {
            C2191g() {
            }

            @Override // p042o7.b
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public InterfaceC1666c7.a get() {
                return new C2310x2(C2186a.this.b);
            }
        }

        /* JADX INFO: renamed from: y7.c$a$h, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: DaggerApplicationComponent.java */
        class C2192h implements h<W6.a> {
            C2192h() {
            }

            @Override // p042o7.b
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public W6.a get() {
                return new C2269n1(C2186a.this.b);
            }
        }

        /* JADX INFO: renamed from: y7.c$a$i, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: DaggerApplicationComponent.java */
        class C2193i implements h<InterfaceC1684e7.a> {
            C2193i() {
            }

            @Override // p042o7.b
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public InterfaceC1684e7.a get() {
                return new L2(C2186a.this.b);
            }
        }

        /* JADX INFO: renamed from: y7.c$a$j, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: DaggerApplicationComponent.java */
        class C2194j implements h<C6.a> {
            C2194j() {
            }

            @Override // p042o7.b
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public C6.a get() {
                return new F(C2186a.this.b);
            }
        }

        /* JADX INFO: renamed from: y7.c$a$k, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: DaggerApplicationComponent.java */
        class C2195k implements h<B6.a> {
            C2195k() {
            }

            @Override // p042o7.b
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public B6.a get() {
                return new C2315z(C2186a.this.b);
            }
        }

        /* JADX INFO: renamed from: y7.c$a$l, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: DaggerApplicationComponent.java */
        class C2196l implements h<D6.a> {
            C2196l() {
            }

            @Override // p042o7.b
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public D6.a get() {
                return new H(C2186a.this.b);
            }
        }

        /* JADX INFO: renamed from: y7.c$a$m, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: DaggerApplicationComponent.java */
        class C2197m implements h<H6.a> {
            C2197m() {
            }

            @Override // p042o7.b
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public H6.a get() {
                return new C2272o0(C2186a.this.b);
            }
        }

        /* JADX INFO: renamed from: y7.c$a$n, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: DaggerApplicationComponent.java */
        class C2198n implements h<G6.a> {
            C2198n() {
            }

            @Override // p042o7.b
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public G6.a get() {
                return new C2233g0(C2186a.this.b);
            }
        }

        /* JADX INFO: renamed from: y7.c$a$o, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: DaggerApplicationComponent.java */
        class C2199o implements h<K6.a> {
            C2199o() {
            }

            @Override // p042o7.b
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public K6.a get() {
                return new C2304w0(C2186a.this.b);
            }
        }

        /* JADX INFO: renamed from: y7.c$a$p, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: DaggerApplicationComponent.java */
        class C2200p implements h<InterfaceC1729j7.a> {
            C2200p() {
            }

            @Override // p042o7.b
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public InterfaceC1729j7.a get() {
                return new y3(C2186a.this.b);
            }
        }

        /* JADX INFO: renamed from: y7.c$a$q, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: DaggerApplicationComponent.java */
        class C2201q implements h<U6.a> {
            C2201q() {
            }

            @Override // p042o7.b
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public U6.a get() {
                return new C2249j1(C2186a.this.b);
            }
        }

        /* JADX INFO: renamed from: y7.c$a$r, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: DaggerApplicationComponent.java */
        class C2202r implements h<S6.a> {
            C2202r() {
            }

            @Override // p042o7.b
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public S6.a get() {
                return new C2229f1(C2186a.this.b);
            }
        }

        /* JADX INFO: renamed from: y7.c$a$s, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: DaggerApplicationComponent.java */
        class C2203s implements h<InterfaceC1738k7.a> {
            C2203s() {
            }

            @Override // p042o7.b
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public InterfaceC1738k7.a get() {
                return new A3(C2186a.this.b);
            }
        }

        /* JADX INFO: renamed from: y7.c$a$t */
        /* JADX INFO: compiled from: DaggerApplicationComponent.java */
        class t implements h<InterfaceC1747l7.a> {
            t() {
            }

            @Override // p042o7.b
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public InterfaceC1747l7.a get() {
                return new E3(C2186a.this.b);
            }
        }

        /* JADX INFO: renamed from: y7.c$a$u */
        /* JADX INFO: compiled from: DaggerApplicationComponent.java */
        class u implements h<InterfaceC1765n7.a> {
            u() {
            }

            @Override // p042o7.b
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public InterfaceC1765n7.a get() {
                return new K3(C2186a.this.b);
            }
        }

        /* JADX INFO: renamed from: y7.c$a$v */
        /* JADX INFO: compiled from: DaggerApplicationComponent.java */
        class v implements h<InterfaceC1844w6.a> {
            v() {
            }

            @Override // p042o7.b
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public InterfaceC1844w6.a get() {
                return new N0(C2186a.this.b);
            }
        }

        /* JADX INFO: renamed from: y7.c$a$w */
        /* JADX INFO: compiled from: DaggerApplicationComponent.java */
        class w implements h<A6.a> {
            w() {
            }

            @Override // p042o7.b
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public A6.a get() {
                return new C2279q(C2186a.this.b);
            }
        }

        /* JADX INFO: renamed from: y7.c$a$x */
        /* JADX INFO: compiled from: DaggerApplicationComponent.java */
        class x implements h<InterfaceC1675d7.a> {
            x() {
            }

            @Override // p042o7.b
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public InterfaceC1675d7.a get() {
                return new J2(C2186a.this.b);
            }
        }

        /* JADX INFO: renamed from: y7.c$a$y */
        /* JADX INFO: compiled from: DaggerApplicationComponent.java */
        class y implements h<InterfaceC1657b7.a> {
            y() {
            }

            @Override // p042o7.b
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public InterfaceC1657b7.a get() {
                return new X1(C2186a.this.b);
            }
        }

        /* JADX INFO: renamed from: y7.c$a$z */
        /* JADX INFO: compiled from: DaggerApplicationComponent.java */
        class z implements h<InterfaceC1693f7.a> {
            z() {
            }

            @Override // p042o7.b
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public InterfaceC1693f7.a get() {
                return new N2(C2186a.this.b);
            }
        }

        private void A1(C1677e0 c1677e0) {
            h<CtokenStandbyPassAttractionService> hVarC = p015f7.c.c(C1784q.a(this.j0));
            this.Y0 = hVarC;
            this.Z0 = p015f7.c.c(m.a(this.T0, this.W0, this.X0, hVarC));
            this.a1 = p015f7.c.c(C1766o.a(this.V0));
            h<Retrofit> hVarC2 = p015f7.c.c(C1823u3.a(this.U0, this.i0, this.Z));
            this.b1 = hVarC2;
            h<AuthorizationCtokenPremierAccessService> hVarC3 = p015f7.c.c(C1667d.a(hVarC2));
            this.c1 = hVarC3;
            h<h8.k> hVarC4 = p015f7.c.c(h8.l.a(this.a1, hVarC3));
            this.d1 = hVarC4;
            this.e1 = p015f7.c.c(C1722j0.a(this.Z0, hVarC4, this.I0));
            this.f1 = p015f7.c.c(C1686f0.a(this.S0));
            this.g1 = p015f7.c.c(C1829v0.a());
            this.h1 = p015f7.c.c(jp.tokyodisneyresort.portalapp.di.modules.A0.a());
            h<Y7.b> hVarC5 = p015f7.c.c(Y7.c.a());
            this.i1 = hVarC5;
            h<Xa.a> hVarC6 = p015f7.c.c(Xa.c.a(this.r0, hVarC5));
            this.j1 = hVarC6;
            this.k1 = p015f7.c.c(C1793r0.a(this.Z, hVarC6));
            h<Retrofit> hVarC7 = p015f7.c.c(jp.tokyodisneyresort.portalapp.di.modules.G3.a(this.Z));
            this.l1 = hVarC7;
            this.m1 = p015f7.c.c(jp.tokyodisneyresort.portalapp.di.modules.G.a(hVarC7));
            this.n1 = p015f7.c.c(C1785q0.a());
            this.o1 = p015f7.c.c(C1776p0.a(this.I0));
            this.p1 = p015f7.c.c(C1695g0.a(this.n1));
            h<ParkInfoService> hVarC8 = p015f7.c.c(jp.tokyodisneyresort.portalapp.di.modules.L.a(this.c0));
            this.q1 = hVarC8;
            h<g8.f> hVarC9 = p015f7.c.c(g8.g.a(hVarC8));
            this.r1 = hVarC9;
            this.s1 = p015f7.c.c(C1811t0.a(hVarC9, this.i1));
            this.t1 = p015f7.c.c(C1820u0.a(this.g1));
            this.u1 = p015f7.c.c(jp.tokyodisneyresort.portalapp.di.modules.Y.a(this.c0));
            this.v1 = p015f7.c.c(C1801s.a(this.j0));
            this.w1 = p015f7.c.c(C1868z3.a(this.X, this.i0, this.Z));
        }

        private void B1(C1677e0 c1677e0) {
            this.x1 = p015f7.c.c(C1748m.a(this.w1));
            h<AuthorizationTicketService> hVarC = p015f7.c.c(C1703h.a(this.p0));
            this.y1 = hVarC;
            this.z1 = p015f7.c.c(p8.r.a(this.u1, this.v1, this.x1, hVarC));
            h<UserService> hVarC2 = p015f7.c.c(C1650b0.a(this.p0));
            this.A1 = hVarC2;
            this.B1 = p015f7.c.c(t8.g.a(hVarC2));
            h<ReservationService> hVarC3 = p015f7.c.c(jp.tokyodisneyresort.portalapp.di.modules.Q.a(this.j0));
            this.C1 = hVarC3;
            this.D1 = p015f7.c.c(n8.f.a(hVarC3));
            this.E1 = p015f7.c.c(jp.tokyodisneyresort.portalapp.di.modules.S.a(this.j0));
            this.F1 = p015f7.c.c(jp.tokyodisneyresort.portalapp.di.modules.T.a(this.j0));
            this.G1 = p015f7.c.c(jp.tokyodisneyresort.portalapp.di.modules.U.a(this.j0));
            h<CtokenEntryRequestFacilitiesService> hVarC4 = p015f7.c.c(C1846x.a(this.j0));
            this.H1 = hVarC4;
            this.I1 = p015f7.c.c(R7.f.a(this.E1, this.F1, this.G1, hVarC4));
            h<DeviceTokenService> hVarC5 = p015f7.c.c(C1819u.a(this.j0));
            this.J1 = hVarC5;
            this.K1 = p015f7.c.c(V7.b.a(hVarC5));
            this.L1 = p015f7.c.c(q8.b.a(this.D1, this.z1, this.Z0, this.M0, this.D0));
            this.M1 = p015f7.c.c(C1864z.a(this.j0));
            h<AuthorizationExperienceShareService> hVarC6 = p015f7.c.c(C1676e.a(this.p0));
            this.N1 = hVarC6;
            h<S7.b> hVarC7 = p015f7.c.c(S7.c.a(this.M1, hVarC6));
            this.O1 = hVarC7;
            this.P1 = p015f7.c.c(C1865z0.a(this.i0, this.B1, this.D1, this.I1, this.z1, this.K1, this.Z0, this.d1, this.I0, this.M0, this.s0, this.L1, hVarC7, this.D0, this.B0, this.k1, this.Z));
            this.Q1 = p015f7.c.c(C1713i0.a(this.h1));
            h<UrlService> hVarC8 = p015f7.c.c(C1641a0.a(this.c0));
            this.R1 = hVarC8;
            this.S1 = p015f7.c.c(s8.e.a(hVarC8));
            h<Retrofit> hVarC9 = p015f7.c.c(C1814t3.a(this.X, this.Z));
            this.T1 = hVarC9;
            h<AppVersionService> hVarC10 = p015f7.c.c(C1649b.a(hVarC9));
            this.U1 = hVarC10;
            this.V1 = p015f7.c.c(K7.c.a(hVarC10));
        }

        private void C1(C1677e0 c1677e0) {
            h<Retrofit> hVarC = p015f7.c.c(jp.tokyodisneyresort.portalapp.di.modules.M3.a(this.Z));
            this.W1 = hVarC;
            h<VideoDownloadService> hVarC2 = p015f7.c.c(C1668d0.a(hVarC));
            this.X1 = hVarC2;
            this.Y1 = p015f7.c.c(u8.e.a(this.Z, hVarC2));
            this.Z1 = p015f7.c.c(C1712i.a(this.c0));
            h<CtokenAvatarService> hVarC3 = p015f7.c.c(C1730k.a(this.j0));
            this.a2 = hVarC3;
            this.b2 = p015f7.c.c(L7.c.a(this.Z1, hVarC3));
            this.c2 = p015f7.c.c(jp.tokyodisneyresort.portalapp.di.modules.M.a(this.j0));
            h<Retrofit> hVarC4 = p015f7.c.c(jp.tokyodisneyresort.portalapp.di.modules.L3.a(this.X, this.Z));
            this.d2 = hVarC4;
            h<VeriTransService> hVarC5 = p015f7.c.c(C1659c0.a(hVarC4));
            this.e2 = hVarC5;
            this.f2 = p015f7.c.c(N7.b.a(this.c2, hVarC5));
            h<Retrofit> hVarC6 = p015f7.c.c(jp.tokyodisneyresort.portalapp.di.modules.K3.a(this.Z));
            this.g2 = hVarC6;
            h<SimpleService> hVarC7 = p015f7.c.c(jp.tokyodisneyresort.portalapp.di.modules.V.a(hVarC6));
            this.h2 = hVarC7;
            this.i2 = p015f7.c.c(f8.m.a(this.Z, hVarC7));
            this.j2 = p015f7.c.c(f8.k.a(this.K0));
            this.k2 = p015f7.c.c(M7.c.a(this.r0));
            this.l2 = p015f7.c.c(a8.d.a(this.g1));
            h<CtokenPriorityPassService> hVarC8 = p015f7.c.c(C1775p.a(this.j0));
            this.m2 = hVarC8;
            this.n2 = p015f7.c.c(i8.i.a(hVarC8));
            this.o2 = p015f7.c.c(E8.c.a(this.V));
            this.p2 = p015f7.c.c(C1856y0.a(this.s0, this.Y1, this.O1, this.k1));
            h<FutureMultiAssignService> hVarC9 = p015f7.c.c(jp.tokyodisneyresort.portalapp.di.modules.C.a(this.p0));
            this.q2 = hVarC9;
            this.r2 = p015f7.c.c(W7.c.a(hVarC9));
            h<TpsTokenService> hVarC10 = p015f7.c.c(jp.tokyodisneyresort.portalapp.di.modules.Z.a(this.c0));
            this.s2 = hVarC10;
            this.t2 = p015f7.c.c(s8.b.a(hVarC10));
            this.u2 = p015f7.c.c(x8.s3.a(this.M0, this.j2, this.B1, this.k2));
        }

        private void D1(C1677e0 c1677e0) {
            this.v2 = p015f7.c.c(d8.c.a());
            this.w2 = p015f7.c.c(x8.C3.a(this.v0));
            this.x2 = p015f7.c.c(x8.h.a(this.v2, this.I0, this.t2));
            this.y2 = p015f7.c.c(C1802s0.a());
            h<RecommendGoodsService> hVarC = p015f7.c.c(jp.tokyodisneyresort.portalapp.di.modules.P.a(this.j0));
            this.z2 = hVarC;
            this.A2 = p015f7.c.c(m8.b.a(hVarC));
        }

        private q0 E1(q0 q0Var) {
            r0.m(q0Var, L1());
            r0.f(q0Var, u1());
            r0.a(q0Var, this.V.get());
            r0.k(q0Var, this.N0.get());
            r0.i(q0Var, this.Q0.get());
            r0.j(q0Var, this.R0.get());
            r0.d(q0Var, this.S0.get());
            r0.b(q0Var, this.e1.get());
            r0.c(q0Var, this.f1.get());
            r0.e(q0Var, u1());
            r0.h(q0Var, this.g1.get());
            r0.l(q0Var, this.h1.get());
            r0.g(q0Var, this.k1.get());
            return q0Var;
        }

        private FilterActivity F1(FilterActivity filterActivity) {
            r0.m(filterActivity, L1());
            r0.f(filterActivity, u1());
            r0.a(filterActivity, this.V.get());
            r0.k(filterActivity, this.N0.get());
            r0.i(filterActivity, this.Q0.get());
            r0.j(filterActivity, this.R0.get());
            r0.d(filterActivity, this.S0.get());
            r0.b(filterActivity, this.e1.get());
            r0.c(filterActivity, this.f1.get());
            r0.e(filterActivity, u1());
            r0.h(filterActivity, this.g1.get());
            r0.l(filterActivity, this.h1.get());
            r0.g(filterActivity, this.k1.get());
            h9.k.c(filterActivity, this.n1.get());
            h9.k.a(filterActivity, this.o1.get());
            h9.k.b(filterActivity, this.p1.get());
            return filterActivity;
        }

        private OlcApplication G1(OlcApplication olcApplication) {
            p065v7.e.a(olcApplication, v1());
            return olcApplication;
        }

        private G8.f H1(G8.f fVar) {
            G8.g.e(fVar, this.Q0.get());
            G8.g.f(fVar, this.R0.get());
            G8.g.c(fVar, this.s1.get());
            G8.g.d(fVar, this.t1.get());
            G8.g.b(fVar, this.V.get());
            G8.g.a(fVar, u1());
            return fVar;
        }

        private jp.tokyodisneyresort.portalapp.ui.common.map.G I1(jp.tokyodisneyresort.portalapp.ui.common.map.G g) {
            jp.tokyodisneyresort.portalapp.ui.common.map.H.a(g, this.m1.get());
            return g;
        }

        private Map<Class<?>, b<dagger.android.a.InterfaceC0080a<?>>> J1() {
            return AbstractC1926u.b(45).f(DebugSettingsActivity.class, this.c).f(MainActivity.class, this.d).f(LoginActivity.class, this.e).f(LoginOneIDActivity.class, this.f).f(AvatarSelectActivity.class, this.g).f(TicketDetailActivity.class, this.h).f(ParkInformationActivity.class, this.i).f(NewsListActivity.class, this.j).f(PhotoKeyActivity.class, this.k).f(PhotoActivity.class, this.l).f(PhotoMapActivity.class, this.m).f(TicketQRScanActivity.class, this.n).f(EntryRequestActivity.class, this.o).f(EntryRequestInfoActivity.class, this.p).f(RefactoredFastPassActivity.class, this.q).f(PriorityPassActivity.class, this.r).f(OnlineCheckInActivity.class, this.s).f(PushLoadingActivity.class, this.t).f(DetailActivity.class, this.u).f(DetailMapActivity.class, this.v).f(FacilityDetailActivity.class, this.w).f(ExperienceShareActivity.class, this.x).f(FutureMultiAssignActivity.class, this.y).f(TpsTicketSelectActivity.class, this.z).f(NicknameChangeActivity.class, this.A).f(NewsDetailActivity.class, this.B).f(TpsWebViewActivity.class, this.C).f(Tvc2WebViewActivity.class, this.D).f(UserSettingsActivity.class, this.E).f(M8.b.class, this.F).f(PurchaseHistoryActivity.class, this.G).f(PremierAccessActivity.class, this.H).f(RecommendFoodsDetailActivity.class, this.I).f(MobileOrderWebViewActivity.class, this.J).f(MobileOrderConflictActivity.class, this.K).f(MobileOrderTicketSelectActivity.class, this.L).f(MessageDetailActivity.class, this.M).f(MessageListActivity.class, this.N).f(FunderfulQRScanActivity.class, this.O).f(SpotLightDetailActivity.class, this.P).f(UseDateSelectActivity.class, this.Q).f(NotificationSettingsActivity.class, this.R).f(BrazeRoutingActivity.class, this.S).f(GoodsBarcodeScanActivity.class, this.T).f(JoinGroupIdActivity.class, this.U).a();
        }

        private Map<Class<? extends androidx.lifecycle.I>, b<androidx.lifecycle.I>> K1() {
            return AbstractC1926u.m(BaseScreenStore.class, this.W);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public androidx.lifecycle.K.b L1() {
            return jp.tokyodisneyresort.portalapp.di.modules.B0.c(K1());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public x8.e u1() {
            return C1740l0.a(this.i0.get(), this.s0.get(), this.v0.get(), this.x0.get(), this.z0.get(), this.B0.get(), this.D0.get(), this.I0.get(), this.M0.get());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public DispatchingAndroidInjector<Object> v1() {
            return dagger.android.b.a(J1(), AbstractC1926u.l());
        }

        private void w1(C1677e0 c1677e0) {
            this.c = new C2195k();
            this.d = new v();
            this.e = new G();
            this.f = new N();
            this.g = new O();
            this.h = new P();
            this.i = new Q();
            this.j = new R();
            this.k = new S();
            this.l = new C0130a();
            this.m = new C2187b();
            this.n = new C0131c();
            this.o = new C2188d();
            this.p = new C2189e();
            this.q = new C2190f();
            this.r = new C2191g();
            this.s = new C2192h();
            this.t = new C2193i();
            this.u = new C2194j();
            this.v = new C2196l();
            this.w = new C2197m();
            this.x = new C2198n();
            this.y = new C2199o();
            this.z = new C2200p();
            this.A = new C2201q();
        }

        private void x1(C1677e0 c1677e0) {
            this.B = new C2202r();
            this.C = new C2203s();
            this.D = new t();
            this.E = new u();
            this.F = new w();
            this.G = new x();
            this.H = new y();
            this.I = new z();
            this.J = new A();
            this.K = new B();
            this.L = new C();
            this.M = new D();
            this.N = new E();
            this.O = new F();
            this.P = new H();
            this.Q = new I();
            this.R = new J();
            this.S = new K();
            this.T = new L();
            this.U = new M();
            h<d> hVarC = p015f7.c.c(C1767o0.a());
            this.V = hVarC;
            this.W = C1749m0.a(hVarC);
            this.X = p015f7.c.c(jp.tokyodisneyresort.portalapp.di.modules.E3.a());
            h<Application> hVarC2 = p015f7.c.c(jp.tokyodisneyresort.portalapp.di.modules.C0.a(c1677e0));
            this.Y = hVarC2;
            this.Z = p015f7.c.c(C1758n0.a(hVarC2));
        }

        private void y1(C1677e0 c1677e0) {
            h<Retrofit> hVarC = p015f7.c.c(jp.tokyodisneyresort.portalapp.di.modules.H3.a(this.X, this.Z));
            this.a0 = hVarC;
            this.b0 = p015f7.c.c(jp.tokyodisneyresort.portalapp.di.modules.D.a(hVarC));
            h<Retrofit> hVarC2 = p015f7.c.c(jp.tokyodisneyresort.portalapp.di.modules.I3.a(this.X, this.Z));
            this.c0 = hVarC2;
            this.d0 = p015f7.c.c(jp.tokyodisneyresort.portalapp.di.modules.F.a(hVarC2));
            h<Retrofit> hVarC3 = p015f7.c.c(C1841w3.a(this.X, this.Z));
            this.e0 = hVarC3;
            this.f0 = p015f7.c.c(C1685f.a(hVarC3));
            h<Retrofit> hVarC4 = p015f7.c.c(jp.tokyodisneyresort.portalapp.di.modules.B3.a(this.X, this.Z));
            this.g0 = hVarC4;
            h<DeviceRegisterService> hVarC5 = p015f7.c.c(C1810t.a(hVarC4));
            this.h0 = hVarC5;
            h<Z7.e> hVarC6 = p015f7.c.c(Z7.f.a(this.b0, this.d0, this.f0, hVarC5));
            this.i0 = hVarC6;
            h<Retrofit> hVarC7 = p015f7.c.c(jp.tokyodisneyresort.portalapp.di.modules.A3.a(this.X, hVarC6, this.Z));
            this.j0 = hVarC7;
            this.k0 = p015f7.c.c(jp.tokyodisneyresort.portalapp.di.modules.J.a(hVarC7));
            h<Retrofit> hVarC8 = p015f7.c.c(C1832v3.a(this.X, this.Z, this.i0));
            this.l0 = hVarC8;
            this.m0 = p015f7.c.c(jp.tokyodisneyresort.portalapp.di.modules.E.a(hVarC8));
            h<Retrofit> hVarC9 = p015f7.c.c(jp.tokyodisneyresort.portalapp.di.modules.C3.a(this.Z, this.X, this.i0));
            this.n0 = hVarC9;
            this.o0 = p015f7.c.c(C1837w.a(hVarC9));
            h<Retrofit> hVarC10 = p015f7.c.c(C1850x3.a(this.X, this.i0, this.Z));
            this.p0 = hVarC10;
            this.q0 = p015f7.c.c(C1694g.a(hVarC10));
            h<ClientAnalyticsService> hVarC11 = p015f7.c.c(C1721j.a(this.c0));
            this.r0 = hVarC11;
            this.s0 = p015f7.c.c(e8.o.a(this.k0, this.m0, this.o0, this.q0, hVarC11));
            h<Retrofit> hVarC12 = p015f7.c.c(jp.tokyodisneyresort.portalapp.di.modules.D3.a(this.Z, this.X));
            this.t0 = hVarC12;
            h<ApplicationService> hVarC13 = p015f7.c.c(C1658c.a(hVarC12));
            this.u0 = hVarC13;
            this.v0 = p015f7.c.c(J7.d.a(hVarC13));
            h<SpotlightService> hVarC14 = p015f7.c.c(jp.tokyodisneyresort.portalapp.di.modules.W.a(this.n0));
            this.w0 = hVarC14;
            this.x0 = p015f7.c.c(o8.c.a(hVarC14));
            this.y0 = p015f7.c.c(jp.tokyodisneyresort.portalapp.di.modules.O.a(this.t0));
        }

        private void z1(C1677e0 c1677e0) {
            this.z0 = p015f7.c.c(l8.c.a(this.y0));
            h<RadioNodeService> hVarC = p015f7.c.c(jp.tokyodisneyresort.portalapp.di.modules.N.a(this.j0));
            this.A0 = hVarC;
            this.B0 = p015f7.c.c(j8.d.a(hVarC));
            h<CtokenMobileOrderService> hVarC2 = p015f7.c.c(jp.tokyodisneyresort.portalapp.di.modules.H.a(this.j0));
            this.C0 = hVarC2;
            this.D0 = p015f7.c.c(b8.g.a(hVarC2));
            this.E0 = p015f7.c.c(jp.tokyodisneyresort.portalapp.di.modules.B.a(this.c0));
            h<Retrofit> hVarC3 = p015f7.c.c(jp.tokyodisneyresort.portalapp.di.modules.F3.a(this.X, this.Z));
            this.F0 = hVarC3;
            this.G0 = p015f7.c.c(jp.tokyodisneyresort.portalapp.di.modules.A.a(hVarC3));
            h<ETagFacilityService> hVarC4 = p015f7.c.c(C1828v.a(this.n0));
            this.H0 = hVarC4;
            this.I0 = p015f7.c.c(T7.g.a(this.E0, this.G0, hVarC4));
            this.J0 = p015f7.c.c(jp.tokyodisneyresort.portalapp.di.modules.K.a(this.c0));
            this.K0 = p015f7.c.c(C1757n.a(this.j0));
            h<EtagOnlinePhotoService> hVarC5 = p015f7.c.c(C1855y.a(this.n0));
            this.L0 = hVarC5;
            this.M0 = p015f7.c.c(f8.h.a(this.J0, this.K0, hVarC5));
            this.N0 = p015f7.c.c(C1847x0.a());
            h<NewsService> hVarC6 = p015f7.c.c(jp.tokyodisneyresort.portalapp.di.modules.I.a(this.c0));
            this.O0 = hVarC6;
            h<d8.i> hVarC7 = p015f7.c.c(d8.j.a(hVarC6));
            this.P0 = hVarC7;
            this.Q0 = p015f7.c.c(C1838w0.a(hVarC7));
            this.R0 = p015f7.c.c(C1704h0.a(this.N0));
            this.S0 = p015f7.c.c(C1731k0.a());
            this.T0 = p015f7.c.c(C1739l.a(this.j0));
            h<p047q6.e> hVarC8 = p015f7.c.c(jp.tokyodisneyresort.portalapp.di.modules.J3.a());
            this.U0 = hVarC8;
            h<Retrofit> hVarC9 = p015f7.c.c(C1859y3.a(hVarC8, this.i0, this.Z));
            this.V0 = hVarC9;
            this.W0 = p015f7.c.c(jp.tokyodisneyresort.portalapp.di.modules.r.a(hVarC9));
            this.X0 = p015f7.c.c(jp.tokyodisneyresort.portalapp.di.modules.X.a(this.c0));
        }

        @Override // p077y7.a
        public p a(V7 v9) {
            g.b(v9);
            return new M3(this.b, v9);
        }

        @Override // p077y7.a
        public f b(jp.tokyodisneyresort.portalapp.di.modules.M1 m1) {
            g.b(m1);
            return new C2280q0(this.b, m1);
        }

        @Override // p077y7.a
        public l c(C1770o3 c1770o3) {
            g.b(c1770o3);
            return new C2224e1(this.b, c1770o3);
        }

        @Override // p077y7.a
        public o d(C1799r6 c1799r6) {
            g.b(c1799r6);
            return new X2(this.b, c1799r6);
        }

        @Override // p077y7.a
        public b e(jp.tokyodisneyresort.portalapp.di.modules.K0 k0) {
            g.b(k0);
            return new C2311y(this.b, k0);
        }

        @Override // p077y7.a
        public void f(q0 q0Var) {
            E1(q0Var);
        }

        @Override // p077y7.a
        public m g(C1789q4 c1789q4) {
            g.b(c1789q4);
            return new D1(this.b, c1789q4);
        }

        @Override // p077y7.a
        public void h(G8.f fVar) {
            H1(fVar);
        }

        @Override // p077y7.a
        public i i(jp.tokyodisneyresort.portalapp.di.modules.Y1 y1) {
            g.b(y1);
            return new C2292t0(this.b, y1);
        }

        @Override // p077y7.a
        public void j(FilterActivity filterActivity) {
            F1(filterActivity);
        }

        @Override // p077y7.a
        public e k(jp.tokyodisneyresort.portalapp.di.modules.W0 w0) {
            g.b(w0);
            return new J(this.b, w0);
        }

        @Override // p077y7.a
        public void l(OlcApplication olcApplication) {
            G1(olcApplication);
        }

        @Override // p077y7.a
        public j m(C1822u2 c1822u2) {
            g.b(c1822u2);
            return new G0(this.b, c1822u2);
        }

        @Override // p077y7.a
        public h n(jp.tokyodisneyresort.portalapp.di.modules.U1 u1) {
            g.b(u1);
            return new C2288s0(this.b, u1);
        }

        @Override // p077y7.a
        public n o(Z4 z8) {
            g.b(z8);
            return new W1(this.b, z8);
        }

        @Override // p077y7.a
        public g p(jp.tokyodisneyresort.portalapp.di.modules.Q1 q1) {
            g.b(q1);
            return new C2284r0(this.b, q1);
        }

        @Override // p077y7.a
        public k q(jp.tokyodisneyresort.portalapp.di.modules.C2 c2) {
            g.b(c2);
            return new P0(this.b, c2);
        }

        @Override // p077y7.a
        public void r(jp.tokyodisneyresort.portalapp.ui.common.map.G g) {
            I1(g);
        }

        private C2186a(C1677e0 c1677e0) {
            this.b = this;
            w1(c1677e0);
            x1(c1677e0);
            y1(c1677e0);
            z1(c1677e0);
            A1(c1677e0);
            B1(c1677e0);
            C1(c1677e0);
            D1(c1677e0);
        }
    }

    /* JADX INFO: renamed from: y7.c$a0, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class C2204a0 implements InterfaceC1768o1.a {
        private final C2186a a;
        private final N b;

        @Override // dagger.android.a.InterfaceC0080a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public InterfaceC1768o1 a(EntryRequestTicketConfirmFragment entryRequestTicketConfirmFragment) {
            g.b(entryRequestTicketConfirmFragment);
            return new C2209b0(this.a, this.b, entryRequestTicketConfirmFragment);
        }

        private C2204a0(C2186a c2186a, N n) {
            this.a = c2186a;
            this.b = n;
        }
    }

    /* JADX INFO: renamed from: y7.c$a1, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class C2205a1 implements InterfaceC1725j3.a {
        private final C2186a a;
        private final Z0 b;

        @Override // dagger.android.a.InterfaceC0080a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public InterfaceC1725j3 a(x9.q qVar) {
            g.b(qVar);
            return new C2210b1(this.a, this.b, qVar);
        }

        private C2205a1(C2186a c2186a, Z0 z0) {
            this.a = c2186a;
            this.b = z0;
        }
    }

    /* JADX INFO: renamed from: y7.c$a2, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class C2206a2 implements InterfaceC1691f5 {
        private final C2186a a;
        private final Y1 b;
        private final C2206a2 c;

        private PremierAccessAuthorizeFragment c(PremierAccessAuthorizeFragment premierAccessAuthorizeFragment) {
            p012e7.c.a(premierAccessAuthorizeFragment, this.b.n());
            ia.m.b(premierAccessAuthorizeFragment, (d) this.b.c.get());
            ia.m.c(premierAccessAuthorizeFragment, (PremierAccessScreenStore) this.b.v.get());
            ia.m.a(premierAccessAuthorizeFragment, (x8.o3) this.b.r.get());
            return premierAccessAuthorizeFragment;
        }

        @Override // dagger.android.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(PremierAccessAuthorizeFragment premierAccessAuthorizeFragment) {
            c(premierAccessAuthorizeFragment);
        }

        private C2206a2(C2186a c2186a, Y1 y1, PremierAccessAuthorizeFragment premierAccessAuthorizeFragment) {
            this.c = this;
            this.a = c2186a;
            this.b = y1;
        }
    }

    /* JADX INFO: renamed from: y7.c$a3, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class C2207a3 implements V4.a {
        private final C2186a a;
        private final J1 b;

        @Override // dagger.android.a.InterfaceC0080a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public V4 a(RideShotScanFragment rideShotScanFragment) {
            g.b(rideShotScanFragment);
            return new C2212b3(this.a, this.b, rideShotScanFragment);
        }

        private C2207a3(C2186a c2186a, J1 j1) {
            this.a = c2186a;
            this.b = j1;
        }
    }

    /* JADX INFO: renamed from: y7.c$b, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class C2208b implements InterfaceC1681e4.a {
        private final C2186a a;
        private final C2273o1 b;

        @Override // dagger.android.a.InterfaceC0080a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public InterfaceC1681e4 a(AssignFragment assignFragment) {
            g.b(assignFragment);
            return new C0132c(this.a, this.b, assignFragment);
        }

        private C2208b(C2186a c2186a, C2273o1 c2273o1) {
            this.a = c2186a;
            this.b = c2273o1;
        }
    }

    /* JADX INFO: renamed from: y7.c$b0, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class C2209b0 implements InterfaceC1768o1 {
        private final C2186a a;
        private final N b;
        private final C2209b0 c;

        /* JADX WARN: Multi-variable type inference failed */
        private EntryRequestTicketConfirmFragment c(EntryRequestTicketConfirmFragment entryRequestTicketConfirmFragment) {
            p012e7.c.a(entryRequestTicketConfirmFragment, this.b.g());
            W8.M0.b(entryRequestTicketConfirmFragment, (d) this.a.V.get());
            W8.M0.d(entryRequestTicketConfirmFragment, (EntryRequestScreenStore) this.b.o.get());
            W8.M0.a(entryRequestTicketConfirmFragment, (x8.P) this.b.l.get());
            W8.M0.c(entryRequestTicketConfirmFragment, (p069w7.U) this.a.k1.get());
            return entryRequestTicketConfirmFragment;
        }

        @Override // dagger.android.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(EntryRequestTicketConfirmFragment entryRequestTicketConfirmFragment) {
            c(entryRequestTicketConfirmFragment);
        }

        private C2209b0(C2186a c2186a, N n, EntryRequestTicketConfirmFragment entryRequestTicketConfirmFragment) {
            this.c = this;
            this.a = c2186a;
            this.b = n;
        }
    }

    /* JADX INFO: renamed from: y7.c$b1, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class C2210b1 implements InterfaceC1725j3 {
        private final C2186a a;
        private final Z0 b;
        private final C2210b1 c;

        private x9.q c(x9.q qVar) {
            p012e7.c.a(qVar, this.b.g());
            P8.u.b(qVar, (TicketSelectScreenStore) this.b.j.get());
            P8.u.a(qVar, (y8.b) this.b.k.get());
            x9.r.a(qVar, (d) this.a.V.get());
            return qVar;
        }

        @Override // dagger.android.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(x9.q qVar) {
            c(qVar);
        }

        private C2210b1(C2186a c2186a, Z0 z0, x9.q qVar) {
            this.c = this;
            this.a = c2186a;
            this.b = z0;
        }
    }

    /* JADX INFO: renamed from: y7.c$b2, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class C2211b2 implements InterfaceC1709h5.a {
        private final C2186a a;
        private final Y1 b;

        @Override // dagger.android.a.InterfaceC0080a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public InterfaceC1709h5 a(PremierAccessConfirmFragment premierAccessConfirmFragment) {
            g.b(premierAccessConfirmFragment);
            return new C2215c2(this.a, this.b, premierAccessConfirmFragment);
        }

        private C2211b2(C2186a c2186a, Y1 y1) {
            this.a = c2186a;
            this.b = y1;
        }
    }

    /* JADX INFO: renamed from: y7.c$b3, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class C2212b3 implements V4 {
        private final C2186a a;
        private final J1 b;
        private final C2212b3 c;

        /* JADX WARN: Multi-variable type inference failed */
        private RideShotScanFragment c(RideShotScanFragment rideShotScanFragment) {
            p012e7.c.a(rideShotScanFragment, this.b.g());
            t.c(rideShotScanFragment, (LocationStoreWrapper) this.a.g1.get());
            t.a(rideShotScanFragment, (d) this.a.V.get());
            t.e(rideShotScanFragment, (PhotoScreenStore) this.b.t.get());
            t.d(rideShotScanFragment, (h3) this.b.u.get());
            t.b(rideShotScanFragment, (p069w7.U) this.a.k1.get());
            return rideShotScanFragment;
        }

        @Override // dagger.android.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(RideShotScanFragment rideShotScanFragment) {
            c(rideShotScanFragment);
        }

        private C2212b3(C2186a c2186a, J1 j1, RideShotScanFragment rideShotScanFragment) {
            this.c = this;
            this.a = c2186a;
            this.b = j1;
        }
    }

    /* JADX INFO: renamed from: y7.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class C0132c implements InterfaceC1681e4 {
        private final C2186a a;
        private final C2273o1 b;
        private final C0132c c;

        /* JADX WARN: Multi-variable type inference failed */
        private AssignFragment c(AssignFragment assignFragment) {
            p012e7.c.a(assignFragment, this.b.f());
            D9.j.b(assignFragment, (p069w7.U) this.a.k1.get());
            D9.j.a(assignFragment, (d) this.a.V.get());
            D9.j.d(assignFragment, (OnlineCheckInScreenStore) this.b.q.get());
            D9.j.c(assignFragment, (x8.X2) this.a.p2.get());
            return assignFragment;
        }

        @Override // dagger.android.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(AssignFragment assignFragment) {
            c(assignFragment);
        }

        private C0132c(C2186a c2186a, C2273o1 c2273o1, AssignFragment assignFragment) {
            this.c = this;
            this.a = c2186a;
            this.b = c2273o1;
        }
    }

    /* JADX INFO: renamed from: y7.c$c0, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class C2213c0 implements InterfaceC1777p1.a {
        private final C2186a a;
        private final N b;

        @Override // dagger.android.a.InterfaceC0080a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public InterfaceC1777p1 a(EntryRequestTicketSelectFragment entryRequestTicketSelectFragment) {
            g.b(entryRequestTicketSelectFragment);
            return new C2218d0(this.a, this.b, entryRequestTicketSelectFragment);
        }

        private C2213c0(C2186a c2186a, N n) {
            this.a = c2186a;
            this.b = n;
        }
    }

    /* JADX INFO: renamed from: y7.c$c1, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class C2214c1 implements R6.a {
        private final C2186a a;

        @Override // dagger.android.a.InterfaceC0080a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public R6 a(MobileOrderWebViewActivity mobileOrderWebViewActivity) {
            g.b(mobileOrderWebViewActivity);
            return new C2219d1(this.a, new C1680e3(), mobileOrderWebViewActivity);
        }

        private C2214c1(C2186a c2186a) {
            this.a = c2186a;
        }
    }

    /* JADX INFO: renamed from: y7.c$c2, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class C2215c2 implements InterfaceC1709h5 {
        private final C2186a a;
        private final Y1 b;
        private final C2215c2 c;

        /* JADX WARN: Multi-variable type inference failed */
        private PremierAccessConfirmFragment c(PremierAccessConfirmFragment premierAccessConfirmFragment) {
            p012e7.c.a(premierAccessConfirmFragment, this.b.n());
            ia.N.b(premierAccessConfirmFragment, (d) this.b.c.get());
            ia.N.d(premierAccessConfirmFragment, (PremierAccessScreenStore) this.b.v.get());
            ia.N.a(premierAccessConfirmFragment, (x8.o3) this.b.r.get());
            ia.N.c(premierAccessConfirmFragment, (p069w7.U) this.a.k1.get());
            return premierAccessConfirmFragment;
        }

        @Override // dagger.android.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(PremierAccessConfirmFragment premierAccessConfirmFragment) {
            c(premierAccessConfirmFragment);
        }

        private C2215c2(C2186a c2186a, Y1 y1, PremierAccessConfirmFragment premierAccessConfirmFragment) {
            this.c = this;
            this.a = c2186a;
            this.b = y1;
        }
    }

    /* JADX INFO: renamed from: y7.c$c3, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class C2216c3 implements jp.tokyodisneyresort.portalapp.di.modules.G1.a {
        private final C2186a a;
        private final C2276p0 b;

        @Override // dagger.android.a.InterfaceC0080a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public jp.tokyodisneyresort.portalapp.di.modules.G1 a(ServiceDetailFragment serviceDetailFragment) {
            g.b(serviceDetailFragment);
            return new C2221d3(this.a, this.b, serviceDetailFragment);
        }

        private C2216c3(C2186a c2186a, C2276p0 c2276p0) {
            this.a = c2186a;
            this.b = c2276p0;
        }
    }

    /* JADX INFO: renamed from: y7.c$d, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class C2217d implements InterfaceC1690f4.a {
        private final C2186a a;
        private final C2273o1 b;

        @Override // dagger.android.a.InterfaceC0080a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public InterfaceC1690f4 a(AttentionFragment attentionFragment) {
            g.b(attentionFragment);
            return new C2222e(this.a, this.b, attentionFragment);
        }

        private C2217d(C2186a c2186a, C2273o1 c2273o1) {
            this.a = c2186a;
            this.b = c2273o1;
        }
    }

    /* JADX INFO: renamed from: y7.c$d0, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class C2218d0 implements InterfaceC1777p1 {
        private final C2186a a;
        private final N b;
        private final C2218d0 c;

        /* JADX WARN: Multi-variable type inference failed */
        private EntryRequestTicketSelectFragment c(EntryRequestTicketSelectFragment entryRequestTicketSelectFragment) {
            p012e7.c.a(entryRequestTicketSelectFragment, this.b.g());
            e1.b(entryRequestTicketSelectFragment, (d) this.a.V.get());
            e1.e(entryRequestTicketSelectFragment, (EntryRequestScreenStore) this.b.o.get());
            e1.a(entryRequestTicketSelectFragment, (x8.P) this.b.l.get());
            e1.d(entryRequestTicketSelectFragment, (LocationStoreWrapper) this.a.g1.get());
            e1.c(entryRequestTicketSelectFragment, (p069w7.U) this.a.k1.get());
            return entryRequestTicketSelectFragment;
        }

        @Override // dagger.android.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(EntryRequestTicketSelectFragment entryRequestTicketSelectFragment) {
            c(entryRequestTicketSelectFragment);
        }

        private C2218d0(C2186a c2186a, N n, EntryRequestTicketSelectFragment entryRequestTicketSelectFragment) {
            this.c = this;
            this.a = c2186a;
            this.b = n;
        }
    }

    /* JADX INFO: renamed from: y7.c$d1, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class C2219d1 implements R6 {
        private final C2186a a;
        private final C2219d1 b;
        private h<androidx.lifecycle.I> c;
        private h<MobileOrderWebViewActivity> d;
        private h e;
        private h<androidx.lifecycle.K.b> f;
        private h<MobileOrderScreenStore> g;
        private h<c8.e> h;
        private h<x8.P1> i;

        private void b(C1680e3 c1680e3, MobileOrderWebViewActivity mobileOrderWebViewActivity) {
            this.c = p015f7.c.c(C1707h3.a(c1680e3, this.a.V));
            this.d = e.a(mobileOrderWebViewActivity);
            f fVarB = f.b(2).c(BaseScreenStore.class, this.a.W).c(MobileOrderScreenStore.class, this.c).b();
            this.e = fVarB;
            jp.tokyodisneyresort.portalapp.di.modules.B0 b0A = jp.tokyodisneyresort.portalapp.di.modules.B0.a(fVarB);
            this.f = b0A;
            this.g = p015f7.c.c(C1698g3.a(c1680e3, this.d, b0A));
            this.h = c8.f.a(this.a.D1, this.a.z1, this.a.Z0, this.a.I0, this.a.d1, this.a.D0);
            this.i = p015f7.c.c(C1689f3.a(c1680e3, this.a.D0, this.a.I0, this.a.z1, this.h, this.a.i0, this.a.B1));
        }

        /* JADX WARN: Multi-variable type inference failed */
        private MobileOrderWebViewActivity d(MobileOrderWebViewActivity mobileOrderWebViewActivity) {
            r0.m(mobileOrderWebViewActivity, f());
            r0.f(mobileOrderWebViewActivity, this.a.u1());
            r0.a(mobileOrderWebViewActivity, (d) this.a.V.get());
            r0.k(mobileOrderWebViewActivity, (NewsStoreWrapper) this.a.N0.get());
            r0.i(mobileOrderWebViewActivity, (x8.R2) this.a.Q0.get());
            r0.j(mobileOrderWebViewActivity, (q) this.a.R0.get());
            r0.d(mobileOrderWebViewActivity, (BaseFastPassStoreWrapper) this.a.S0.get());
            r0.b(mobileOrderWebViewActivity, (x8.d) this.a.e1.get());
            r0.c(mobileOrderWebViewActivity, (q) this.a.f1.get());
            r0.e(mobileOrderWebViewActivity, this.a.u1());
            r0.h(mobileOrderWebViewActivity, (LocationStoreWrapper) this.a.g1.get());
            r0.l(mobileOrderWebViewActivity, (UserStoreWrapper) this.a.h1.get());
            r0.g(mobileOrderWebViewActivity, (p069w7.U) this.a.k1.get());
            h0.b(mobileOrderWebViewActivity, (d) this.a.V.get());
            h0.c(mobileOrderWebViewActivity, this.g.get());
            h0.a(mobileOrderWebViewActivity, this.i.get());
            return mobileOrderWebViewActivity;
        }

        private Map<Class<? extends androidx.lifecycle.I>, b<androidx.lifecycle.I>> e() {
            return AbstractC1926u.n(BaseScreenStore.class, this.a.W, MobileOrderScreenStore.class, this.c);
        }

        private androidx.lifecycle.K.b f() {
            return jp.tokyodisneyresort.portalapp.di.modules.B0.c(e());
        }

        @Override // dagger.android.a
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void a(MobileOrderWebViewActivity mobileOrderWebViewActivity) {
            d(mobileOrderWebViewActivity);
        }

        private C2219d1(C2186a c2186a, C1680e3 c1680e3, MobileOrderWebViewActivity mobileOrderWebViewActivity) {
            this.b = this;
            this.a = c2186a;
            b(c1680e3, mobileOrderWebViewActivity);
        }
    }

    /* JADX INFO: renamed from: y7.c$d2, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class C2220d2 implements InterfaceC1718i5.a {
        private final C2186a a;
        private final Y1 b;

        @Override // dagger.android.a.InterfaceC0080a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public InterfaceC1718i5 a(PremierAccessConflictFragment premierAccessConflictFragment) {
            g.b(premierAccessConflictFragment);
            return new C2225e2(this.a, this.b, premierAccessConflictFragment);
        }

        private C2220d2(C2186a c2186a, Y1 y1) {
            this.a = c2186a;
            this.b = y1;
        }
    }

    /* JADX INFO: renamed from: y7.c$d3, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class C2221d3 implements jp.tokyodisneyresort.portalapp.di.modules.G1 {
        private final C2186a a;
        private final C2276p0 b;
        private final C2221d3 c;

        private ServiceDetailFragment c(ServiceDetailFragment serviceDetailFragment) {
            p012e7.c.a(serviceDetailFragment, this.b.g());
            u.a(serviceDetailFragment, (d) this.a.V.get());
            u.c(serviceDetailFragment, (FacilityDetailCommonScreenStore) this.b.n.get());
            u.b(serviceDetailFragment, (x8.W) this.b.o.get());
            return serviceDetailFragment;
        }

        @Override // dagger.android.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(ServiceDetailFragment serviceDetailFragment) {
            c(serviceDetailFragment);
        }

        private C2221d3(C2186a c2186a, C2276p0 c2276p0, ServiceDetailFragment serviceDetailFragment) {
            this.c = this;
            this.a = c2186a;
            this.b = c2276p0;
        }
    }

    /* JADX INFO: renamed from: y7.c$e, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class C2222e implements InterfaceC1690f4 {
        private final C2186a a;
        private final C2273o1 b;
        private final C2222e c;

        /* JADX WARN: Multi-variable type inference failed */
        private AttentionFragment c(AttentionFragment attentionFragment) {
            p012e7.c.a(attentionFragment, this.b.f());
            F9.d.b(attentionFragment, (p069w7.U) this.a.k1.get());
            F9.d.a(attentionFragment, (d) this.a.V.get());
            F9.d.d(attentionFragment, (OnlineCheckInScreenStore) this.b.q.get());
            F9.d.c(attentionFragment, (x8.X2) this.a.p2.get());
            return attentionFragment;
        }

        @Override // dagger.android.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(AttentionFragment attentionFragment) {
            c(attentionFragment);
        }

        private C2222e(C2186a c2186a, C2273o1 c2273o1, AttentionFragment attentionFragment) {
            this.c = this;
            this.a = c2186a;
            this.b = c2273o1;
        }
    }

    /* JADX INFO: renamed from: y7.c$e0, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class C2223e0 implements InterfaceC1786q1.a {
        private final C2186a a;
        private final N b;

        @Override // dagger.android.a.InterfaceC0080a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public InterfaceC1786q1 a(EntryRequestTimeSelectFragment entryRequestTimeSelectFragment) {
            g.b(entryRequestTimeSelectFragment);
            return new C2228f0(this.a, this.b, entryRequestTimeSelectFragment);
        }

        private C2223e0(C2186a c2186a, N n) {
            this.a = c2186a;
            this.b = n;
        }
    }

    /* JADX INFO: renamed from: y7.c$e1, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class C2224e1 implements l {
        private final C2186a a;
        private final C2224e1 b;
        private h<c8.e> c;
        private h<x8.N2> d;
        private h<MyTabContentStoreWrapper> e;
        private h<q<D8.A>> f;

        private void b(C1770o3 c1770o3) {
            this.c = c8.f.a(this.a.D1, this.a.z1, this.a.Z0, this.a.I0, this.a.d1, this.a.D0);
            this.d = p015f7.c.c(C1788q3.a(c1770o3, this.a.z1, this.a.D1, this.a.Z0, this.a.d1, this.a.I0, this.a.M0, this.a.s0, this.c, this.a.L1, this.a.O1, this.a.x0, this.a.B1, this.a.M0, this.a.j2, this.a.D0, this.a.B0, this.a.k2, this.a.k1));
            h<MyTabContentStoreWrapper> hVarC = p015f7.c.c(C1796r3.a(c1770o3));
            this.e = hVarC;
            this.f = p015f7.c.c(C1779p3.a(c1770o3, hVarC));
        }

        /* JADX WARN: Multi-variable type inference failed */
        private MyTabContentView c(MyTabContentView myTabContentView) {
            jp.tokyodisneyresort.portalapp.ui.main.my.z3.a(myTabContentView, this.d.get());
            jp.tokyodisneyresort.portalapp.ui.main.my.z3.e(myTabContentView, this.e.get());
            jp.tokyodisneyresort.portalapp.ui.main.my.z3.b(myTabContentView, this.f.get());
            jp.tokyodisneyresort.portalapp.ui.main.my.z3.f(myTabContentView, (o4) this.a.P1.get());
            jp.tokyodisneyresort.portalapp.ui.main.my.z3.h(myTabContentView, (UserStoreWrapper) this.a.h1.get());
            jp.tokyodisneyresort.portalapp.ui.main.my.z3.g(myTabContentView, (q) this.a.Q1.get());
            jp.tokyodisneyresort.portalapp.ui.main.my.z3.d(myTabContentView, (LocationStoreWrapper) this.a.g1.get());
            jp.tokyodisneyresort.portalapp.ui.main.my.z3.c(myTabContentView, (p069w7.U) this.a.k1.get());
            return myTabContentView;
        }

        @Override // p077y7.l
        public void a(MyTabContentView myTabContentView) {
            c(myTabContentView);
        }

        private C2224e1(C2186a c2186a, C1770o3 c1770o3) {
            this.b = this;
            this.a = c2186a;
            b(c1770o3);
        }
    }

    /* JADX INFO: renamed from: y7.c$e2, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class C2225e2 implements InterfaceC1718i5 {
        private final C2186a a;
        private final Y1 b;
        private final C2225e2 c;

        /* JADX WARN: Multi-variable type inference failed */
        private PremierAccessConflictFragment c(PremierAccessConflictFragment premierAccessConflictFragment) {
            p012e7.c.a(premierAccessConflictFragment, this.b.n());
            ia.X.b(premierAccessConflictFragment, (d) this.b.c.get());
            ia.X.d(premierAccessConflictFragment, (PremierAccessScreenStore) this.b.v.get());
            ia.X.a(premierAccessConflictFragment, (x8.o3) this.b.r.get());
            ia.X.c(premierAccessConflictFragment, (p069w7.U) this.a.k1.get());
            return premierAccessConflictFragment;
        }

        @Override // dagger.android.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(PremierAccessConflictFragment premierAccessConflictFragment) {
            c(premierAccessConflictFragment);
        }

        private C2225e2(C2186a c2186a, Y1 y1, PremierAccessConflictFragment premierAccessConflictFragment) {
            this.c = this;
            this.a = c2186a;
            this.b = y1;
        }
    }

    /* JADX INFO: renamed from: y7.c$e3, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class C2226e3 implements jp.tokyodisneyresort.portalapp.di.modules.H1.a {
        private final C2186a a;
        private final C2276p0 b;

        @Override // dagger.android.a.InterfaceC0080a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public jp.tokyodisneyresort.portalapp.di.modules.H1 a(ShopDetailFragment shopDetailFragment) {
            g.b(shopDetailFragment);
            return new C2231f3(this.a, this.b, shopDetailFragment);
        }

        private C2226e3(C2186a c2186a, C2276p0 c2276p0) {
            this.a = c2186a;
            this.b = c2276p0;
        }
    }

    /* JADX INFO: renamed from: y7.c$f, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class C2227f implements jp.tokyodisneyresort.portalapp.di.modules.C1.a {
        private final C2186a a;
        private final C2276p0 b;

        @Override // dagger.android.a.InterfaceC0080a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public jp.tokyodisneyresort.portalapp.di.modules.C1 a(AttractionDetailFragment attractionDetailFragment) {
            g.b(attractionDetailFragment);
            return new C2232g(this.a, this.b, attractionDetailFragment);
        }

        private C2227f(C2186a c2186a, C2276p0 c2276p0) {
            this.a = c2186a;
            this.b = c2276p0;
        }
    }

    /* JADX INFO: renamed from: y7.c$f0, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class C2228f0 implements InterfaceC1786q1 {
        private final C2186a a;
        private final N b;
        private final C2228f0 c;

        /* JADX WARN: Multi-variable type inference failed */
        private EntryRequestTimeSelectFragment c(EntryRequestTimeSelectFragment entryRequestTimeSelectFragment) {
            p012e7.c.a(entryRequestTimeSelectFragment, this.b.g());
            w1.b(entryRequestTimeSelectFragment, (d) this.a.V.get());
            w1.d(entryRequestTimeSelectFragment, (EntryRequestScreenStore) this.b.o.get());
            w1.a(entryRequestTimeSelectFragment, (x8.P) this.b.l.get());
            w1.c(entryRequestTimeSelectFragment, (p069w7.U) this.a.k1.get());
            return entryRequestTimeSelectFragment;
        }

        @Override // dagger.android.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(EntryRequestTimeSelectFragment entryRequestTimeSelectFragment) {
            c(entryRequestTimeSelectFragment);
        }

        private C2228f0(C2186a c2186a, N n, EntryRequestTimeSelectFragment entryRequestTimeSelectFragment) {
            this.c = this;
            this.a = c2186a;
            this.b = n;
        }
    }

    /* JADX INFO: renamed from: y7.c$f1, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class C2229f1 implements S6.a {
        private final C2186a a;

        @Override // dagger.android.a.InterfaceC0080a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public S6 a(NewsDetailActivity newsDetailActivity) {
            g.b(newsDetailActivity);
            return new C2234g1(this.a, new jp.tokyodisneyresort.portalapp.di.modules.N3(), newsDetailActivity);
        }

        private C2229f1(C2186a c2186a) {
            this.a = c2186a;
        }
    }

    /* JADX INFO: renamed from: y7.c$f2, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class C2230f2 implements InterfaceC1727j5.a {
        private final C2186a a;
        private final Y1 b;

        @Override // dagger.android.a.InterfaceC0080a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public InterfaceC1727j5 a(PremierAccessFacilityDetailFragment premierAccessFacilityDetailFragment) {
            g.b(premierAccessFacilityDetailFragment);
            return new C2235g2(this.a, this.b, premierAccessFacilityDetailFragment);
        }

        private C2230f2(C2186a c2186a, Y1 y1) {
            this.a = c2186a;
            this.b = y1;
        }
    }

    /* JADX INFO: renamed from: y7.c$f3, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class C2231f3 implements jp.tokyodisneyresort.portalapp.di.modules.H1 {
        private final C2186a a;
        private final C2276p0 b;
        private final C2231f3 c;

        private ShopDetailFragment c(ShopDetailFragment shopDetailFragment) {
            p012e7.c.a(shopDetailFragment, this.b.g());
            u.a(shopDetailFragment, (d) this.a.V.get());
            u.c(shopDetailFragment, (FacilityDetailCommonScreenStore) this.b.n.get());
            u.b(shopDetailFragment, (x8.W) this.b.o.get());
            return shopDetailFragment;
        }

        @Override // dagger.android.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(ShopDetailFragment shopDetailFragment) {
            c(shopDetailFragment);
        }

        private C2231f3(C2186a c2186a, C2276p0 c2276p0, ShopDetailFragment shopDetailFragment) {
            this.c = this;
            this.a = c2186a;
            this.b = c2276p0;
        }
    }

    /* JADX INFO: renamed from: y7.c$g, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class C2232g implements jp.tokyodisneyresort.portalapp.di.modules.C1 {
        private final C2186a a;
        private final C2276p0 b;
        private final C2232g c;

        private AttractionDetailFragment c(AttractionDetailFragment attractionDetailFragment) {
            p012e7.c.a(attractionDetailFragment, this.b.g());
            u.a(attractionDetailFragment, (d) this.a.V.get());
            u.c(attractionDetailFragment, (FacilityDetailCommonScreenStore) this.b.n.get());
            u.b(attractionDetailFragment, (x8.W) this.b.o.get());
            return attractionDetailFragment;
        }

        @Override // dagger.android.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(AttractionDetailFragment attractionDetailFragment) {
            c(attractionDetailFragment);
        }

        private C2232g(C2186a c2186a, C2276p0 c2276p0, AttractionDetailFragment attractionDetailFragment) {
            this.c = this;
            this.a = c2186a;
            this.b = c2276p0;
        }
    }

    /* JADX INFO: renamed from: y7.c$g0, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class C2233g0 implements G6.a {
        private final C2186a a;

        @Override // dagger.android.a.InterfaceC0080a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public G6 a(ExperienceShareActivity experienceShareActivity) {
            g.b(experienceShareActivity);
            return new C2238h0(this.a, new C1821u1(), experienceShareActivity);
        }

        private C2233g0(C2186a c2186a) {
            this.a = c2186a;
        }
    }

    /* JADX INFO: renamed from: y7.c$g1, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class C2234g1 implements S6 {
        private final C2186a a;
        private final C2234g1 b;
        private h<androidx.lifecycle.I> c;
        private h<NewsDetailActivity> d;
        private h e;
        private h<androidx.lifecycle.K.b> f;
        private h<NewsDetailScreenStore> g;
        private h<x8.S2> h;

        private void b(jp.tokyodisneyresort.portalapp.di.modules.N3 n3, NewsDetailActivity newsDetailActivity) {
            this.c = p015f7.c.c(Q3.a(n3, this.a.V));
            this.d = e.a(newsDetailActivity);
            f fVarB = f.b(2).c(BaseScreenStore.class, this.a.W).c(NewsDetailScreenStore.class, this.c).b();
            this.e = fVarB;
            jp.tokyodisneyresort.portalapp.di.modules.B0 b0A = jp.tokyodisneyresort.portalapp.di.modules.B0.a(fVarB);
            this.f = b0A;
            this.g = p015f7.c.c(jp.tokyodisneyresort.portalapp.di.modules.P3.a(n3, this.d, b0A));
            this.h = p015f7.c.c(jp.tokyodisneyresort.portalapp.di.modules.O3.a(n3, this.a.P0));
        }

        /* JADX WARN: Multi-variable type inference failed */
        private NewsDetailActivity d(NewsDetailActivity newsDetailActivity) {
            r0.m(newsDetailActivity, f());
            r0.f(newsDetailActivity, this.a.u1());
            r0.a(newsDetailActivity, (d) this.a.V.get());
            r0.k(newsDetailActivity, (NewsStoreWrapper) this.a.N0.get());
            r0.i(newsDetailActivity, (x8.R2) this.a.Q0.get());
            r0.j(newsDetailActivity, (q) this.a.R0.get());
            r0.d(newsDetailActivity, (BaseFastPassStoreWrapper) this.a.S0.get());
            r0.b(newsDetailActivity, (x8.d) this.a.e1.get());
            r0.c(newsDetailActivity, (q) this.a.f1.get());
            r0.e(newsDetailActivity, this.a.u1());
            r0.h(newsDetailActivity, (LocationStoreWrapper) this.a.g1.get());
            r0.l(newsDetailActivity, (UserStoreWrapper) this.a.h1.get());
            r0.g(newsDetailActivity, (p069w7.U) this.a.k1.get());
            y9.E.b(newsDetailActivity, (d) this.a.V.get());
            y9.E.c(newsDetailActivity, this.g.get());
            y9.E.a(newsDetailActivity, this.h.get());
            return newsDetailActivity;
        }

        private Map<Class<? extends androidx.lifecycle.I>, b<androidx.lifecycle.I>> e() {
            return AbstractC1926u.n(BaseScreenStore.class, this.a.W, NewsDetailScreenStore.class, this.c);
        }

        private androidx.lifecycle.K.b f() {
            return jp.tokyodisneyresort.portalapp.di.modules.B0.c(e());
        }

        @Override // dagger.android.a
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void a(NewsDetailActivity newsDetailActivity) {
            d(newsDetailActivity);
        }

        private C2234g1(C2186a c2186a, jp.tokyodisneyresort.portalapp.di.modules.N3 n3, NewsDetailActivity newsDetailActivity) {
            this.b = this;
            this.a = c2186a;
            b(n3, newsDetailActivity);
        }
    }

    /* JADX INFO: renamed from: y7.c$g2, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class C2235g2 implements InterfaceC1727j5 {
        private final C2186a a;
        private final Y1 b;
        private final C2235g2 c;

        private PremierAccessFacilityDetailFragment c(PremierAccessFacilityDetailFragment premierAccessFacilityDetailFragment) {
            p012e7.c.a(premierAccessFacilityDetailFragment, this.b.n());
            N8.f.a(premierAccessFacilityDetailFragment, (FacilityDetailScreenStore) this.b.z.get());
            l0.c(premierAccessFacilityDetailFragment, (PremierAccessScreenStore) this.b.v.get());
            l0.a(premierAccessFacilityDetailFragment, (x8.o3) this.b.r.get());
            l0.b(premierAccessFacilityDetailFragment, (d) this.b.c.get());
            return premierAccessFacilityDetailFragment;
        }

        @Override // dagger.android.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(PremierAccessFacilityDetailFragment premierAccessFacilityDetailFragment) {
            c(premierAccessFacilityDetailFragment);
        }

        private C2235g2(C2186a c2186a, Y1 y1, PremierAccessFacilityDetailFragment premierAccessFacilityDetailFragment) {
            this.c = this;
            this.a = c2186a;
            this.b = y1;
        }
    }

    /* JADX INFO: renamed from: y7.c$g3, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class C2236g3 implements InterfaceC1753m4.a {
        private final C2186a a;
        private final C2273o1 b;

        @Override // dagger.android.a.InterfaceC0080a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public InterfaceC1753m4 a(SmartKeyFragment smartKeyFragment) {
            g.b(smartKeyFragment);
            return new C2241h3(this.a, this.b, smartKeyFragment);
        }

        private C2236g3(C2186a c2186a, C2273o1 c2273o1) {
            this.a = c2186a;
            this.b = c2273o1;
        }
    }

    /* JADX INFO: renamed from: y7.c$h, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class C2237h implements J4.a {
        private final C2186a a;
        private final J1 b;

        @Override // dagger.android.a.InterfaceC0080a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public J4 a(AuthorizeWebViewFragment authorizeWebViewFragment) {
            g.b(authorizeWebViewFragment);
            return new C2242i(this.a, this.b, authorizeWebViewFragment);
        }

        private C2237h(C2186a c2186a, J1 j1) {
            this.a = c2186a;
            this.b = j1;
        }
    }

    /* JADX INFO: renamed from: y7.c$h0, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class C2238h0 implements G6 {
        private final C2186a a;
        private final C2238h0 b;
        private h<androidx.lifecycle.I> c;
        private h<InterfaceC1830v1.a> d;
        private h<InterfaceC1839w1.a> e;
        private h<InterfaceC1848x1.a> f;
        private h<ExperienceShareActivity> g;
        private h h;
        private h<androidx.lifecycle.K.b> i;
        private h<ExperienceShareScreenStore> j;
        private h<x8.U> k;

        /* JADX INFO: renamed from: y7.c$h0$a */
        /* JADX INFO: compiled from: DaggerApplicationComponent.java */
        class a implements h<InterfaceC1830v1.a> {
            a() {
            }

            @Override // p042o7.b
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public InterfaceC1830v1.a get() {
                return new C2243i0(C2238h0.this.a, C2238h0.this.b);
            }
        }

        /* JADX INFO: renamed from: y7.c$h0$b */
        /* JADX INFO: compiled from: DaggerApplicationComponent.java */
        class b implements h<InterfaceC1839w1.a> {
            b() {
            }

            @Override // p042o7.b
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public InterfaceC1839w1.a get() {
                return new C2253k0(C2238h0.this.a, C2238h0.this.b);
            }
        }

        /* JADX INFO: renamed from: y7.c$h0$c, reason: collision with other inner class name */
        /* JADX INFO: compiled from: DaggerApplicationComponent.java */
        class C0133c implements h<InterfaceC1848x1.a> {
            C0133c() {
            }

            @Override // p042o7.b
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public InterfaceC1848x1.a get() {
                return new C2263m0(C2238h0.this.a, C2238h0.this.b);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public DispatchingAndroidInjector<Object> g() {
            return dagger.android.b.a(k(), AbstractC1926u.l());
        }

        private void h(C1821u1 c1821u1, ExperienceShareActivity experienceShareActivity) {
            this.c = p015f7.c.c(jp.tokyodisneyresort.portalapp.di.modules.A1.a(c1821u1, this.a.V));
            this.d = new a();
            this.e = new b();
            this.f = new C0133c();
            this.g = e.a(experienceShareActivity);
            f fVarB = f.b(2).c(BaseScreenStore.class, this.a.W).c(ExperienceShareScreenStore.class, this.c).b();
            this.h = fVarB;
            jp.tokyodisneyresort.portalapp.di.modules.B0 b0A = jp.tokyodisneyresort.portalapp.di.modules.B0.a(fVarB);
            this.i = b0A;
            this.j = p015f7.c.c(C1866z1.a(c1821u1, this.g, b0A));
            this.k = p015f7.c.c(C1857y1.a(c1821u1, this.a.O1, this.a.s0, this.a.L1));
        }

        /* JADX WARN: Multi-variable type inference failed */
        private ExperienceShareActivity j(ExperienceShareActivity experienceShareActivity) {
            r0.m(experienceShareActivity, m());
            r0.f(experienceShareActivity, this.a.u1());
            r0.a(experienceShareActivity, (d) this.a.V.get());
            r0.k(experienceShareActivity, (NewsStoreWrapper) this.a.N0.get());
            r0.i(experienceShareActivity, (x8.R2) this.a.Q0.get());
            r0.j(experienceShareActivity, (q) this.a.R0.get());
            r0.d(experienceShareActivity, (BaseFastPassStoreWrapper) this.a.S0.get());
            r0.b(experienceShareActivity, (x8.d) this.a.e1.get());
            r0.c(experienceShareActivity, (q) this.a.f1.get());
            r0.e(experienceShareActivity, this.a.u1());
            r0.h(experienceShareActivity, (LocationStoreWrapper) this.a.g1.get());
            r0.l(experienceShareActivity, (UserStoreWrapper) this.a.h1.get());
            r0.g(experienceShareActivity, (p069w7.U) this.a.k1.get());
            Z8.d.a(experienceShareActivity, g());
            Z8.d.b(experienceShareActivity, (d) this.a.V.get());
            Z8.d.d(experienceShareActivity, this.j.get());
            Z8.d.c(experienceShareActivity, this.k.get());
            return experienceShareActivity;
        }

        private Map<Class<?>, p042o7.b<dagger.android.a.InterfaceC0080a<?>>> k() {
            return AbstractC1926u.b(48).f(DebugSettingsActivity.class, this.a.c).f(MainActivity.class, this.a.d).f(LoginActivity.class, this.a.e).f(LoginOneIDActivity.class, this.a.f).f(AvatarSelectActivity.class, this.a.g).f(TicketDetailActivity.class, this.a.h).f(ParkInformationActivity.class, this.a.i).f(NewsListActivity.class, this.a.j).f(PhotoKeyActivity.class, this.a.k).f(PhotoActivity.class, this.a.l).f(PhotoMapActivity.class, this.a.m).f(TicketQRScanActivity.class, this.a.n).f(EntryRequestActivity.class, this.a.o).f(EntryRequestInfoActivity.class, this.a.p).f(RefactoredFastPassActivity.class, this.a.q).f(PriorityPassActivity.class, this.a.r).f(OnlineCheckInActivity.class, this.a.s).f(PushLoadingActivity.class, this.a.t).f(DetailActivity.class, this.a.u).f(DetailMapActivity.class, this.a.v).f(FacilityDetailActivity.class, this.a.w).f(ExperienceShareActivity.class, this.a.x).f(FutureMultiAssignActivity.class, this.a.y).f(TpsTicketSelectActivity.class, this.a.z).f(NicknameChangeActivity.class, this.a.A).f(NewsDetailActivity.class, this.a.B).f(TpsWebViewActivity.class, this.a.C).f(Tvc2WebViewActivity.class, this.a.D).f(UserSettingsActivity.class, this.a.E).f(M8.b.class, this.a.F).f(PurchaseHistoryActivity.class, this.a.G).f(PremierAccessActivity.class, this.a.H).f(RecommendFoodsDetailActivity.class, this.a.I).f(MobileOrderWebViewActivity.class, this.a.J).f(MobileOrderConflictActivity.class, this.a.K).f(MobileOrderTicketSelectActivity.class, this.a.L).f(MessageDetailActivity.class, this.a.M).f(MessageListActivity.class, this.a.N).f(FunderfulQRScanActivity.class, this.a.O).f(SpotLightDetailActivity.class, this.a.P).f(UseDateSelectActivity.class, this.a.Q).f(NotificationSettingsActivity.class, this.a.R).f(BrazeRoutingActivity.class, this.a.S).f(GoodsBarcodeScanActivity.class, this.a.T).f(JoinGroupIdActivity.class, this.a.U).f(ExperienceShareGroupMemberListFragment.class, this.d).f(ExperienceShareRoomKeyUserListFragment.class, this.e).f(ExperienceShareRoomKeyUserSelectFragment.class, this.f).a();
        }

        private Map<Class<? extends androidx.lifecycle.I>, p042o7.b<androidx.lifecycle.I>> l() {
            return AbstractC1926u.n(BaseScreenStore.class, this.a.W, ExperienceShareScreenStore.class, this.c);
        }

        private androidx.lifecycle.K.b m() {
            return jp.tokyodisneyresort.portalapp.di.modules.B0.c(l());
        }

        @Override // dagger.android.a
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public void a(ExperienceShareActivity experienceShareActivity) {
            j(experienceShareActivity);
        }

        private C2238h0(C2186a c2186a, C1821u1 c1821u1, ExperienceShareActivity experienceShareActivity) {
            this.b = this;
            this.a = c2186a;
            h(c1821u1, experienceShareActivity);
        }
    }

    /* JADX INFO: renamed from: y7.c$h1, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class C2239h1 implements T6.a {
        private final C2186a a;

        @Override // dagger.android.a.InterfaceC0080a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public T6 a(NewsListActivity newsListActivity) {
            g.b(newsListActivity);
            return new C2244i1(this.a, new R3(), newsListActivity);
        }

        private C2239h1(C2186a c2186a) {
            this.a = c2186a;
        }
    }

    /* JADX INFO: renamed from: y7.c$h2, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class C2240h2 implements InterfaceC1736k5.a {
        private final C2186a a;
        private final Y1 b;

        @Override // dagger.android.a.InterfaceC0080a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public InterfaceC1736k5 a(PremierAccessFacilitySelectFragment premierAccessFacilitySelectFragment) {
            g.b(premierAccessFacilitySelectFragment);
            return new C2245i2(this.a, this.b, premierAccessFacilitySelectFragment);
        }

        private C2240h2(C2186a c2186a, Y1 y1) {
            this.a = c2186a;
            this.b = y1;
        }
    }

    /* JADX INFO: renamed from: y7.c$h3, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class C2241h3 implements InterfaceC1753m4 {
        private final C2186a a;
        private final C2273o1 b;
        private final C2241h3 c;

        /* JADX WARN: Multi-variable type inference failed */
        private SmartKeyFragment c(SmartKeyFragment smartKeyFragment) {
            p012e7.c.a(smartKeyFragment, this.b.f());
            K9.H.b(smartKeyFragment, (p069w7.U) this.a.k1.get());
            K9.H.a(smartKeyFragment, (d) this.a.V.get());
            K9.H.d(smartKeyFragment, (OnlineCheckInScreenStore) this.b.q.get());
            K9.H.c(smartKeyFragment, (x8.X2) this.a.p2.get());
            return smartKeyFragment;
        }

        @Override // dagger.android.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(SmartKeyFragment smartKeyFragment) {
            c(smartKeyFragment);
        }

        private C2241h3(C2186a c2186a, C2273o1 c2273o1, SmartKeyFragment smartKeyFragment) {
            this.c = this;
            this.a = c2186a;
            this.b = c2273o1;
        }
    }

    /* JADX INFO: renamed from: y7.c$i, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class C2242i implements J4 {
        private final C2186a a;
        private final J1 b;
        private final C2242i c;

        private AuthorizeWebViewFragment c(AuthorizeWebViewFragment authorizeWebViewFragment) {
            p012e7.c.a(authorizeWebViewFragment, this.b.g());
            Q9.j.a(authorizeWebViewFragment, (d) this.a.V.get());
            Q9.j.c(authorizeWebViewFragment, (PhotoScreenStore) this.b.t.get());
            Q9.j.b(authorizeWebViewFragment, (h3) this.b.u.get());
            return authorizeWebViewFragment;
        }

        @Override // dagger.android.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(AuthorizeWebViewFragment authorizeWebViewFragment) {
            c(authorizeWebViewFragment);
        }

        private C2242i(C2186a c2186a, J1 j1, AuthorizeWebViewFragment authorizeWebViewFragment) {
            this.c = this;
            this.a = c2186a;
            this.b = j1;
        }
    }

    /* JADX INFO: renamed from: y7.c$i0, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class C2243i0 implements InterfaceC1830v1.a {
        private final C2186a a;
        private final C2238h0 b;

        @Override // dagger.android.a.InterfaceC0080a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public InterfaceC1830v1 a(ExperienceShareGroupMemberListFragment experienceShareGroupMemberListFragment) {
            g.b(experienceShareGroupMemberListFragment);
            return new C2248j0(this.a, this.b, experienceShareGroupMemberListFragment);
        }

        private C2243i0(C2186a c2186a, C2238h0 c2238h0) {
            this.a = c2186a;
            this.b = c2238h0;
        }
    }

    /* JADX INFO: renamed from: y7.c$i1, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class C2244i1 implements T6 {
        private final C2186a a;
        private final C2244i1 b;
        private h<androidx.lifecycle.I> c;
        private h<NewsListActivity> d;
        private h e;
        private h<androidx.lifecycle.K.b> f;
        private h<NewsListScreenStore> g;
        private h<x8.T2> h;

        private void b(R3 r3, NewsListActivity newsListActivity) {
            this.c = p015f7.c.c(U3.a(r3, this.a.V));
            this.d = e.a(newsListActivity);
            f fVarB = f.b(2).c(BaseScreenStore.class, this.a.W).c(NewsListScreenStore.class, this.c).b();
            this.e = fVarB;
            jp.tokyodisneyresort.portalapp.di.modules.B0 b0A = jp.tokyodisneyresort.portalapp.di.modules.B0.a(fVarB);
            this.f = b0A;
            this.g = p015f7.c.c(T3.a(r3, this.d, b0A));
            this.h = p015f7.c.c(S3.a(r3, this.a.P0));
        }

        /* JADX WARN: Multi-variable type inference failed */
        private NewsListActivity d(NewsListActivity newsListActivity) {
            r0.m(newsListActivity, f());
            r0.f(newsListActivity, this.a.u1());
            r0.a(newsListActivity, (d) this.a.V.get());
            r0.k(newsListActivity, (NewsStoreWrapper) this.a.N0.get());
            r0.i(newsListActivity, (x8.R2) this.a.Q0.get());
            r0.j(newsListActivity, (q) this.a.R0.get());
            r0.d(newsListActivity, (BaseFastPassStoreWrapper) this.a.S0.get());
            r0.b(newsListActivity, (x8.d) this.a.e1.get());
            r0.c(newsListActivity, (q) this.a.f1.get());
            r0.e(newsListActivity, this.a.u1());
            r0.h(newsListActivity, (LocationStoreWrapper) this.a.g1.get());
            r0.l(newsListActivity, (UserStoreWrapper) this.a.h1.get());
            r0.g(newsListActivity, (p069w7.U) this.a.k1.get());
            y9.I.a(newsListActivity, (d) this.a.V.get());
            y9.I.c(newsListActivity, this.g.get());
            y9.I.b(newsListActivity, this.h.get());
            return newsListActivity;
        }

        private Map<Class<? extends androidx.lifecycle.I>, b<androidx.lifecycle.I>> e() {
            return AbstractC1926u.n(BaseScreenStore.class, this.a.W, NewsListScreenStore.class, this.c);
        }

        private androidx.lifecycle.K.b f() {
            return jp.tokyodisneyresort.portalapp.di.modules.B0.c(e());
        }

        @Override // dagger.android.a
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void a(NewsListActivity newsListActivity) {
            d(newsListActivity);
        }

        private C2244i1(C2186a c2186a, R3 r3, NewsListActivity newsListActivity) {
            this.b = this;
            this.a = c2186a;
            b(r3, newsListActivity);
        }
    }

    /* JADX INFO: renamed from: y7.c$i2, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class C2245i2 implements InterfaceC1736k5 {
        private final C2186a a;
        private final Y1 b;
        private final C2245i2 c;

        /* JADX WARN: Multi-variable type inference failed */
        private PremierAccessFacilitySelectFragment c(PremierAccessFacilitySelectFragment premierAccessFacilitySelectFragment) {
            p012e7.c.a(premierAccessFacilitySelectFragment, this.b.n());
            l.a(premierAccessFacilitySelectFragment, (FacilitySelectScreenStore) this.b.y.get());
            ia.z0.d(premierAccessFacilitySelectFragment, (PremierAccessScreenStore) this.b.v.get());
            ia.z0.a(premierAccessFacilitySelectFragment, (x8.o3) this.b.r.get());
            ia.z0.b(premierAccessFacilitySelectFragment, (d) this.b.c.get());
            ia.z0.c(premierAccessFacilitySelectFragment, (p069w7.U) this.a.k1.get());
            return premierAccessFacilitySelectFragment;
        }

        @Override // dagger.android.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(PremierAccessFacilitySelectFragment premierAccessFacilitySelectFragment) {
            c(premierAccessFacilitySelectFragment);
        }

        private C2245i2(C2186a c2186a, Y1 y1, PremierAccessFacilitySelectFragment premierAccessFacilitySelectFragment) {
            this.c = this;
            this.a = c2186a;
            this.b = y1;
        }
    }

    /* JADX INFO: renamed from: y7.c$i3, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class C2246i3 implements jp.tokyodisneyresort.portalapp.di.modules.I1.a {
        private final C2186a a;
        private final C2276p0 b;

        @Override // dagger.android.a.InterfaceC0080a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public jp.tokyodisneyresort.portalapp.di.modules.I1 a(SnapPhotoDetailFragment snapPhotoDetailFragment) {
            g.b(snapPhotoDetailFragment);
            return new C2251j3(this.a, this.b, snapPhotoDetailFragment);
        }

        private C2246i3(C2186a c2186a, C2276p0 c2276p0) {
            this.a = c2186a;
            this.b = c2276p0;
        }
    }

    /* JADX INFO: renamed from: y7.c$j, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class C2247j implements InterfaceC1862y6.a {
        private final C2186a a;

        @Override // dagger.android.a.InterfaceC0080a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public InterfaceC1862y6 a(AvatarSelectActivity avatarSelectActivity) {
            g.b(avatarSelectActivity);
            return new C2252k(this.a, new jp.tokyodisneyresort.portalapp.di.modules.D0(), avatarSelectActivity);
        }

        private C2247j(C2186a c2186a) {
            this.a = c2186a;
        }
    }

    /* JADX INFO: renamed from: y7.c$j0, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class C2248j0 implements InterfaceC1830v1 {
        private final C2186a a;
        private final C2238h0 b;
        private final C2248j0 c;

        /* JADX WARN: Multi-variable type inference failed */
        private ExperienceShareGroupMemberListFragment c(ExperienceShareGroupMemberListFragment experienceShareGroupMemberListFragment) {
            p012e7.c.a(experienceShareGroupMemberListFragment, this.b.g());
            a9.I.e(experienceShareGroupMemberListFragment, (UserStoreWrapper) this.a.h1.get());
            a9.I.a(experienceShareGroupMemberListFragment, (d) this.a.V.get());
            a9.I.d(experienceShareGroupMemberListFragment, (ExperienceShareScreenStore) this.b.j.get());
            a9.I.c(experienceShareGroupMemberListFragment, (x8.U) this.b.k.get());
            a9.I.b(experienceShareGroupMemberListFragment, (p069w7.U) this.a.k1.get());
            return experienceShareGroupMemberListFragment;
        }

        @Override // dagger.android.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(ExperienceShareGroupMemberListFragment experienceShareGroupMemberListFragment) {
            c(experienceShareGroupMemberListFragment);
        }

        private C2248j0(C2186a c2186a, C2238h0 c2238h0, ExperienceShareGroupMemberListFragment experienceShareGroupMemberListFragment) {
            this.c = this;
            this.a = c2186a;
            this.b = c2238h0;
        }
    }

    /* JADX INFO: renamed from: y7.c$j1, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class C2249j1 implements U6.a {
        private final C2186a a;

        @Override // dagger.android.a.InterfaceC0080a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public U6 a(NicknameChangeActivity nicknameChangeActivity) {
            g.b(nicknameChangeActivity);
            return new C2254k1(this.a, new V3(), nicknameChangeActivity);
        }

        private C2249j1(C2186a c2186a) {
            this.a = c2186a;
        }
    }

    /* JADX INFO: renamed from: y7.c$j2, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class C2250j2 implements InterfaceC1682e5.a {
        private final C2186a a;
        private final Y1 b;

        @Override // dagger.android.a.InterfaceC0080a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public InterfaceC1682e5 a(PremierAccessPurchaseAgreementFragment premierAccessPurchaseAgreementFragment) {
            g.b(premierAccessPurchaseAgreementFragment);
            return new C2255k2(this.a, this.b, premierAccessPurchaseAgreementFragment);
        }

        private C2250j2(C2186a c2186a, Y1 y1) {
            this.a = c2186a;
            this.b = y1;
        }
    }

    /* JADX INFO: renamed from: y7.c$j3, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class C2251j3 implements jp.tokyodisneyresort.portalapp.di.modules.I1 {
        private final C2186a a;
        private final C2276p0 b;
        private final C2251j3 c;

        private SnapPhotoDetailFragment c(SnapPhotoDetailFragment snapPhotoDetailFragment) {
            p012e7.c.a(snapPhotoDetailFragment, this.b.g());
            u.a(snapPhotoDetailFragment, (d) this.a.V.get());
            u.c(snapPhotoDetailFragment, (FacilityDetailCommonScreenStore) this.b.n.get());
            u.b(snapPhotoDetailFragment, (x8.W) this.b.o.get());
            return snapPhotoDetailFragment;
        }

        @Override // dagger.android.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(SnapPhotoDetailFragment snapPhotoDetailFragment) {
            c(snapPhotoDetailFragment);
        }

        private C2251j3(C2186a c2186a, C2276p0 c2276p0, SnapPhotoDetailFragment snapPhotoDetailFragment) {
            this.c = this;
            this.a = c2186a;
            this.b = c2276p0;
        }
    }

    /* JADX INFO: renamed from: y7.c$k, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class C2252k implements InterfaceC1862y6 {
        private final C2186a a;
        private final C2252k b;
        private h<androidx.lifecycle.I> c;
        private h<AvatarSelectActivity> d;
        private h e;
        private h<androidx.lifecycle.K.b> f;
        private h<AvatarSelectScreenStore> g;
        private h<x8.a> h;

        private void b(jp.tokyodisneyresort.portalapp.di.modules.D0 d0, AvatarSelectActivity avatarSelectActivity) {
            this.c = p015f7.c.c(jp.tokyodisneyresort.portalapp.di.modules.G0.a(d0, this.a.V));
            this.d = e.a(avatarSelectActivity);
            f fVarB = f.b(2).c(BaseScreenStore.class, this.a.W).c(AvatarSelectScreenStore.class, this.c).b();
            this.e = fVarB;
            jp.tokyodisneyresort.portalapp.di.modules.B0 b0A = jp.tokyodisneyresort.portalapp.di.modules.B0.a(fVarB);
            this.f = b0A;
            this.g = p015f7.c.c(jp.tokyodisneyresort.portalapp.di.modules.F0.a(d0, this.d, b0A));
            this.h = p015f7.c.c(jp.tokyodisneyresort.portalapp.di.modules.E0.a(d0, this.a.b2, this.a.B1));
        }

        /* JADX WARN: Multi-variable type inference failed */
        private AvatarSelectActivity d(AvatarSelectActivity avatarSelectActivity) {
            r0.m(avatarSelectActivity, f());
            r0.f(avatarSelectActivity, this.a.u1());
            r0.a(avatarSelectActivity, (d) this.a.V.get());
            r0.k(avatarSelectActivity, (NewsStoreWrapper) this.a.N0.get());
            r0.i(avatarSelectActivity, (x8.R2) this.a.Q0.get());
            r0.j(avatarSelectActivity, (q) this.a.R0.get());
            r0.d(avatarSelectActivity, (BaseFastPassStoreWrapper) this.a.S0.get());
            r0.b(avatarSelectActivity, (x8.d) this.a.e1.get());
            r0.c(avatarSelectActivity, (q) this.a.f1.get());
            r0.e(avatarSelectActivity, this.a.u1());
            r0.h(avatarSelectActivity, (LocationStoreWrapper) this.a.g1.get());
            r0.l(avatarSelectActivity, (UserStoreWrapper) this.a.h1.get());
            r0.g(avatarSelectActivity, (p069w7.U) this.a.k1.get());
            H8.m.a(avatarSelectActivity, (d) this.a.V.get());
            H8.m.c(avatarSelectActivity, this.g.get());
            H8.m.b(avatarSelectActivity, this.h.get());
            return avatarSelectActivity;
        }

        private Map<Class<? extends androidx.lifecycle.I>, b<androidx.lifecycle.I>> e() {
            return AbstractC1926u.n(BaseScreenStore.class, this.a.W, AvatarSelectScreenStore.class, this.c);
        }

        private androidx.lifecycle.K.b f() {
            return jp.tokyodisneyresort.portalapp.di.modules.B0.c(e());
        }

        @Override // dagger.android.a
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void a(AvatarSelectActivity avatarSelectActivity) {
            d(avatarSelectActivity);
        }

        private C2252k(C2186a c2186a, jp.tokyodisneyresort.portalapp.di.modules.D0 d0, AvatarSelectActivity avatarSelectActivity) {
            this.b = this;
            this.a = c2186a;
            b(d0, avatarSelectActivity);
        }
    }

    /* JADX INFO: renamed from: y7.c$k0, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class C2253k0 implements InterfaceC1839w1.a {
        private final C2186a a;
        private final C2238h0 b;

        @Override // dagger.android.a.InterfaceC0080a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public InterfaceC1839w1 a(ExperienceShareRoomKeyUserListFragment experienceShareRoomKeyUserListFragment) {
            g.b(experienceShareRoomKeyUserListFragment);
            return new C2258l0(this.a, this.b, experienceShareRoomKeyUserListFragment);
        }

        private C2253k0(C2186a c2186a, C2238h0 c2238h0) {
            this.a = c2186a;
            this.b = c2238h0;
        }
    }

    /* JADX INFO: renamed from: y7.c$k1, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class C2254k1 implements U6 {
        private final C2186a a;
        private final C2254k1 b;
        private h<androidx.lifecycle.I> c;
        private h<x8.U2> d;
        private h<NicknameChangeActivity> e;
        private h f;
        private h<androidx.lifecycle.K.b> g;
        private h<NicknameChangeScreenStore> h;

        private void b(V3 v3, NicknameChangeActivity nicknameChangeActivity) {
            this.c = p015f7.c.c(Y3.a(v3, this.a.V));
            this.d = p015f7.c.c(W3.a(v3, this.a.z1));
            this.e = e.a(nicknameChangeActivity);
            f fVarB = f.b(2).c(BaseScreenStore.class, this.a.W).c(NicknameChangeScreenStore.class, this.c).b();
            this.f = fVarB;
            jp.tokyodisneyresort.portalapp.di.modules.B0 b0A = jp.tokyodisneyresort.portalapp.di.modules.B0.a(fVarB);
            this.g = b0A;
            this.h = p015f7.c.c(X3.a(v3, this.e, b0A));
        }

        /* JADX WARN: Multi-variable type inference failed */
        private NicknameChangeActivity d(NicknameChangeActivity nicknameChangeActivity) {
            r0.m(nicknameChangeActivity, f());
            r0.f(nicknameChangeActivity, this.a.u1());
            r0.a(nicknameChangeActivity, (d) this.a.V.get());
            r0.k(nicknameChangeActivity, (NewsStoreWrapper) this.a.N0.get());
            r0.i(nicknameChangeActivity, (x8.R2) this.a.Q0.get());
            r0.j(nicknameChangeActivity, (q) this.a.R0.get());
            r0.d(nicknameChangeActivity, (BaseFastPassStoreWrapper) this.a.S0.get());
            r0.b(nicknameChangeActivity, (x8.d) this.a.e1.get());
            r0.c(nicknameChangeActivity, (q) this.a.f1.get());
            r0.e(nicknameChangeActivity, this.a.u1());
            r0.h(nicknameChangeActivity, (LocationStoreWrapper) this.a.g1.get());
            r0.l(nicknameChangeActivity, (UserStoreWrapper) this.a.h1.get());
            r0.g(nicknameChangeActivity, (p069w7.U) this.a.k1.get());
            z9.j.a(nicknameChangeActivity, this.d.get());
            z9.j.c(nicknameChangeActivity, this.h.get());
            z9.j.b(nicknameChangeActivity, (d) this.a.V.get());
            return nicknameChangeActivity;
        }

        private Map<Class<? extends androidx.lifecycle.I>, b<androidx.lifecycle.I>> e() {
            return AbstractC1926u.n(BaseScreenStore.class, this.a.W, NicknameChangeScreenStore.class, this.c);
        }

        private androidx.lifecycle.K.b f() {
            return jp.tokyodisneyresort.portalapp.di.modules.B0.c(e());
        }

        @Override // dagger.android.a
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void a(NicknameChangeActivity nicknameChangeActivity) {
            d(nicknameChangeActivity);
        }

        private C2254k1(C2186a c2186a, V3 v3, NicknameChangeActivity nicknameChangeActivity) {
            this.b = this;
            this.a = c2186a;
            b(v3, nicknameChangeActivity);
        }
    }

    /* JADX INFO: renamed from: y7.c$k2, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class C2255k2 implements InterfaceC1682e5 {
        private final C2186a a;
        private final Y1 b;
        private final C2255k2 c;

        /* JADX WARN: Multi-variable type inference failed */
        private PremierAccessPurchaseAgreementFragment c(PremierAccessPurchaseAgreementFragment premierAccessPurchaseAgreementFragment) {
            p012e7.c.a(premierAccessPurchaseAgreementFragment, this.b.n());
            ia.H0.d(premierAccessPurchaseAgreementFragment, (PremierAccessScreenStore) this.b.v.get());
            ia.H0.b(premierAccessPurchaseAgreementFragment, (d) this.b.c.get());
            ia.H0.a(premierAccessPurchaseAgreementFragment, (x8.o3) this.b.r.get());
            ia.H0.c(premierAccessPurchaseAgreementFragment, (p069w7.U) this.a.k1.get());
            return premierAccessPurchaseAgreementFragment;
        }

        @Override // dagger.android.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(PremierAccessPurchaseAgreementFragment premierAccessPurchaseAgreementFragment) {
            c(premierAccessPurchaseAgreementFragment);
        }

        private C2255k2(C2186a c2186a, Y1 y1, PremierAccessPurchaseAgreementFragment premierAccessPurchaseAgreementFragment) {
            this.c = this;
            this.a = c2186a;
            this.b = y1;
        }
    }

    /* JADX INFO: renamed from: y7.c$k3, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class C2256k3 implements InterfaceC1702g7.a {
        private final C2186a a;

        @Override // dagger.android.a.InterfaceC0080a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public InterfaceC1702g7 a(SpotLightDetailActivity spotLightDetailActivity) {
            g.b(spotLightDetailActivity);
            return new C2261l3(this.a, new C1774o7(), spotLightDetailActivity);
        }

        private C2256k3(C2186a c2186a) {
            this.a = c2186a;
        }
    }

    /* JADX INFO: renamed from: y7.c$l, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class C2257l implements InterfaceC1760n2.a {
        private final C2186a a;
        private final C2316z0 b;

        @Override // dagger.android.a.InterfaceC0080a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public InterfaceC1760n2 a(p9.c cVar) {
            g.b(cVar);
            return new C2262m(this.a, this.b, cVar);
        }

        private C2257l(C2186a c2186a, C2316z0 c2316z0) {
            this.a = c2186a;
            this.b = c2316z0;
        }
    }

    /* JADX INFO: renamed from: y7.c$l0, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class C2258l0 implements InterfaceC1839w1 {
        private final C2186a a;
        private final C2238h0 b;
        private final C2258l0 c;

        /* JADX WARN: Multi-variable type inference failed */
        private ExperienceShareRoomKeyUserListFragment c(ExperienceShareRoomKeyUserListFragment experienceShareRoomKeyUserListFragment) {
            p012e7.c.a(experienceShareRoomKeyUserListFragment, this.b.g());
            c9.q.e(experienceShareRoomKeyUserListFragment, (UserStoreWrapper) this.a.h1.get());
            c9.q.a(experienceShareRoomKeyUserListFragment, (d) this.a.V.get());
            c9.q.d(experienceShareRoomKeyUserListFragment, (ExperienceShareScreenStore) this.b.j.get());
            c9.q.c(experienceShareRoomKeyUserListFragment, (x8.U) this.b.k.get());
            c9.q.b(experienceShareRoomKeyUserListFragment, (p069w7.U) this.a.k1.get());
            return experienceShareRoomKeyUserListFragment;
        }

        @Override // dagger.android.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(ExperienceShareRoomKeyUserListFragment experienceShareRoomKeyUserListFragment) {
            c(experienceShareRoomKeyUserListFragment);
        }

        private C2258l0(C2186a c2186a, C2238h0 c2238h0, ExperienceShareRoomKeyUserListFragment experienceShareRoomKeyUserListFragment) {
            this.c = this;
            this.a = c2186a;
            this.b = c2238h0;
        }
    }

    /* JADX INFO: renamed from: y7.c$l1, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class C2259l1 implements V6.a {
        private final C2186a a;

        @Override // dagger.android.a.InterfaceC0080a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public V6 a(NotificationSettingsActivity notificationSettingsActivity) {
            g.b(notificationSettingsActivity);
            return new C2264m1(this.a, new Z3(), notificationSettingsActivity);
        }

        private C2259l1(C2186a c2186a) {
            this.a = c2186a;
        }
    }

    /* JADX INFO: renamed from: y7.c$l2, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class C2260l2 implements InterfaceC1745l5.a {
        private final C2186a a;
        private final Y1 b;

        @Override // dagger.android.a.InterfaceC0080a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public InterfaceC1745l5 a(PremierAccessSelectAreaFragment premierAccessSelectAreaFragment) {
            g.b(premierAccessSelectAreaFragment);
            return new C2265m2(this.a, this.b, premierAccessSelectAreaFragment);
        }

        private C2260l2(C2186a c2186a, Y1 y1) {
            this.a = c2186a;
            this.b = y1;
        }
    }

    /* JADX INFO: renamed from: y7.c$l3, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class C2261l3 implements InterfaceC1702g7 {
        private final C2186a a;
        private final C2261l3 b;
        private h<androidx.lifecycle.I> c;
        private h<SpotLightDetailActivity> d;
        private h e;
        private h<androidx.lifecycle.K.b> f;
        private h<SpotLightDetailScreenStore> g;

        private void b(C1774o7 c1774o7, SpotLightDetailActivity spotLightDetailActivity) {
            this.c = p015f7.c.c(C1792q7.a(c1774o7, this.a.V));
            this.d = e.a(spotLightDetailActivity);
            f fVarB = f.b(2).c(BaseScreenStore.class, this.a.W).c(SpotLightDetailScreenStore.class, this.c).b();
            this.e = fVarB;
            jp.tokyodisneyresort.portalapp.di.modules.B0 b0A = jp.tokyodisneyresort.portalapp.di.modules.B0.a(fVarB);
            this.f = b0A;
            this.g = p015f7.c.c(C1783p7.a(c1774o7, this.d, b0A));
        }

        /* JADX WARN: Multi-variable type inference failed */
        private SpotLightDetailActivity d(SpotLightDetailActivity spotLightDetailActivity) {
            r0.m(spotLightDetailActivity, f());
            r0.f(spotLightDetailActivity, this.a.u1());
            r0.a(spotLightDetailActivity, (d) this.a.V.get());
            r0.k(spotLightDetailActivity, (NewsStoreWrapper) this.a.N0.get());
            r0.i(spotLightDetailActivity, (x8.R2) this.a.Q0.get());
            r0.j(spotLightDetailActivity, (q) this.a.R0.get());
            r0.d(spotLightDetailActivity, (BaseFastPassStoreWrapper) this.a.S0.get());
            r0.b(spotLightDetailActivity, (x8.d) this.a.e1.get());
            r0.c(spotLightDetailActivity, (q) this.a.f1.get());
            r0.e(spotLightDetailActivity, this.a.u1());
            r0.h(spotLightDetailActivity, (LocationStoreWrapper) this.a.g1.get());
            r0.l(spotLightDetailActivity, (UserStoreWrapper) this.a.h1.get());
            r0.g(spotLightDetailActivity, (p069w7.U) this.a.k1.get());
            l4.a(spotLightDetailActivity, (d) this.a.V.get());
            l4.c(spotLightDetailActivity, this.g.get());
            l4.b(spotLightDetailActivity, (x8.B3) this.a.w2.get());
            l4.d(spotLightDetailActivity, (o4) this.a.P1.get());
            l4.e(spotLightDetailActivity, (q) this.a.Q1.get());
            return spotLightDetailActivity;
        }

        private Map<Class<? extends androidx.lifecycle.I>, b<androidx.lifecycle.I>> e() {
            return AbstractC1926u.n(BaseScreenStore.class, this.a.W, SpotLightDetailScreenStore.class, this.c);
        }

        private androidx.lifecycle.K.b f() {
            return jp.tokyodisneyresort.portalapp.di.modules.B0.c(e());
        }

        @Override // dagger.android.a
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void a(SpotLightDetailActivity spotLightDetailActivity) {
            d(spotLightDetailActivity);
        }

        private C2261l3(C2186a c2186a, C1774o7 c1774o7, SpotLightDetailActivity spotLightDetailActivity) {
            this.b = this;
            this.a = c2186a;
            b(c1774o7, spotLightDetailActivity);
        }
    }

    /* JADX INFO: renamed from: y7.c$m, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class C2262m implements InterfaceC1760n2 {
        private final C2186a a;
        private final C2316z0 b;
        private final C2262m c;

        private p9.c c(p9.c cVar) {
            p012e7.c.a(cVar, this.b.e());
            p9.d.a(cVar, (d) this.a.V.get());
            p9.d.b(cVar, (x8.H0) this.a.y2.get());
            return cVar;
        }

        @Override // dagger.android.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(p9.c cVar) {
            c(cVar);
        }

        private C2262m(C2186a c2186a, C2316z0 c2316z0, p9.c cVar) {
            this.c = this;
            this.a = c2186a;
            this.b = c2316z0;
        }
    }

    /* JADX INFO: renamed from: y7.c$m0, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class C2263m0 implements InterfaceC1848x1.a {
        private final C2186a a;
        private final C2238h0 b;

        @Override // dagger.android.a.InterfaceC0080a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public InterfaceC1848x1 a(ExperienceShareRoomKeyUserSelectFragment experienceShareRoomKeyUserSelectFragment) {
            g.b(experienceShareRoomKeyUserSelectFragment);
            return new C2268n0(this.a, this.b, experienceShareRoomKeyUserSelectFragment);
        }

        private C2263m0(C2186a c2186a, C2238h0 c2238h0) {
            this.a = c2186a;
            this.b = c2238h0;
        }
    }

    /* JADX INFO: renamed from: y7.c$m1, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class C2264m1 implements V6 {
        private final C2186a a;
        private final C2264m1 b;
        private h<androidx.lifecycle.I> c;
        private h<NotificationSettingsActivity> d;
        private h e;
        private h<androidx.lifecycle.K.b> f;
        private h<NotificationSettingsStore> g;
        private h<x8.W2> h;

        private void b(Z3 z3, NotificationSettingsActivity notificationSettingsActivity) {
            this.c = p015f7.c.c(C1663c4.a(z3, this.a.V));
            this.d = e.a(notificationSettingsActivity);
            f fVarB = f.b(2).c(BaseScreenStore.class, this.a.W).c(NotificationSettingsStore.class, this.c).b();
            this.e = fVarB;
            jp.tokyodisneyresort.portalapp.di.modules.B0 b0A = jp.tokyodisneyresort.portalapp.di.modules.B0.a(fVarB);
            this.f = b0A;
            this.g = p015f7.c.c(C1654b4.a(z3, this.d, b0A));
            this.h = p015f7.c.c(C1645a4.a(z3, this.a.B0));
        }

        /* JADX WARN: Multi-variable type inference failed */
        private NotificationSettingsActivity d(NotificationSettingsActivity notificationSettingsActivity) {
            r0.m(notificationSettingsActivity, f());
            r0.f(notificationSettingsActivity, this.a.u1());
            r0.a(notificationSettingsActivity, (d) this.a.V.get());
            r0.k(notificationSettingsActivity, (NewsStoreWrapper) this.a.N0.get());
            r0.i(notificationSettingsActivity, (x8.R2) this.a.Q0.get());
            r0.j(notificationSettingsActivity, (q) this.a.R0.get());
            r0.d(notificationSettingsActivity, (BaseFastPassStoreWrapper) this.a.S0.get());
            r0.b(notificationSettingsActivity, (x8.d) this.a.e1.get());
            r0.c(notificationSettingsActivity, (q) this.a.f1.get());
            r0.e(notificationSettingsActivity, this.a.u1());
            r0.h(notificationSettingsActivity, (LocationStoreWrapper) this.a.g1.get());
            r0.l(notificationSettingsActivity, (UserStoreWrapper) this.a.h1.get());
            r0.g(notificationSettingsActivity, (p069w7.U) this.a.k1.get());
            va.t.b(notificationSettingsActivity, this.a.v1());
            va.t.c(notificationSettingsActivity, (d) this.a.V.get());
            va.t.d(notificationSettingsActivity, this.g.get());
            va.t.a(notificationSettingsActivity, this.h.get());
            return notificationSettingsActivity;
        }

        private Map<Class<? extends androidx.lifecycle.I>, b<androidx.lifecycle.I>> e() {
            return AbstractC1926u.n(BaseScreenStore.class, this.a.W, NotificationSettingsStore.class, this.c);
        }

        private androidx.lifecycle.K.b f() {
            return jp.tokyodisneyresort.portalapp.di.modules.B0.c(e());
        }

        @Override // dagger.android.a
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void a(NotificationSettingsActivity notificationSettingsActivity) {
            d(notificationSettingsActivity);
        }

        private C2264m1(C2186a c2186a, Z3 z3, NotificationSettingsActivity notificationSettingsActivity) {
            this.b = this;
            this.a = c2186a;
            b(z3, notificationSettingsActivity);
        }
    }

    /* JADX INFO: renamed from: y7.c$m2, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class C2265m2 implements InterfaceC1745l5 {
        private final C2186a a;
        private final Y1 b;
        private final C2265m2 c;

        /* JADX WARN: Multi-variable type inference failed */
        private PremierAccessSelectAreaFragment c(PremierAccessSelectAreaFragment premierAccessSelectAreaFragment) {
            p012e7.c.a(premierAccessSelectAreaFragment, this.b.n());
            c1.d(premierAccessSelectAreaFragment, (PremierAccessScreenStore) this.b.v.get());
            c1.a(premierAccessSelectAreaFragment, (x8.o3) this.b.r.get());
            c1.b(premierAccessSelectAreaFragment, (d) this.b.c.get());
            c1.c(premierAccessSelectAreaFragment, (p069w7.U) this.a.k1.get());
            return premierAccessSelectAreaFragment;
        }

        @Override // dagger.android.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(PremierAccessSelectAreaFragment premierAccessSelectAreaFragment) {
            c(premierAccessSelectAreaFragment);
        }

        private C2265m2(C2186a c2186a, Y1 y1, PremierAccessSelectAreaFragment premierAccessSelectAreaFragment) {
            this.c = this;
            this.a = c2186a;
            this.b = y1;
        }
    }

    /* JADX INFO: renamed from: y7.c$m3, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class C2266m3 implements InterfaceC1692f6.a {
        private final C2186a a;
        private final Q2 b;

        @Override // dagger.android.a.InterfaceC0080a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public InterfaceC1692f6 a(StandbyPassFacilityDetailFragment standbyPassFacilityDetailFragment) {
            g.b(standbyPassFacilityDetailFragment);
            return new n3(this.a, this.b, standbyPassFacilityDetailFragment);
        }

        private C2266m3(C2186a c2186a, Q2 q2) {
            this.a = c2186a;
            this.b = q2;
        }
    }

    /* JADX INFO: renamed from: y7.c$n, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class C2267n implements InterfaceC1871z6.a {
        private final C2186a a;

        @Override // dagger.android.a.InterfaceC0080a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public InterfaceC1871z6 a(BrazeRoutingActivity brazeRoutingActivity) {
            g.b(brazeRoutingActivity);
            return new C2271o(this.a, new jp.tokyodisneyresort.portalapp.di.modules.H0(), brazeRoutingActivity);
        }

        private C2267n(C2186a c2186a) {
            this.a = c2186a;
        }
    }

    /* JADX INFO: renamed from: y7.c$n0, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class C2268n0 implements InterfaceC1848x1 {
        private final C2186a a;
        private final C2238h0 b;
        private final C2268n0 c;

        /* JADX WARN: Multi-variable type inference failed */
        private ExperienceShareRoomKeyUserSelectFragment c(ExperienceShareRoomKeyUserSelectFragment experienceShareRoomKeyUserSelectFragment) {
            p012e7.c.a(experienceShareRoomKeyUserSelectFragment, this.b.g());
            c9.D.a(experienceShareRoomKeyUserSelectFragment, (d) this.a.V.get());
            c9.D.d(experienceShareRoomKeyUserSelectFragment, (ExperienceShareScreenStore) this.b.j.get());
            c9.D.c(experienceShareRoomKeyUserSelectFragment, (x8.U) this.b.k.get());
            c9.D.b(experienceShareRoomKeyUserSelectFragment, (p069w7.U) this.a.k1.get());
            return experienceShareRoomKeyUserSelectFragment;
        }

        @Override // dagger.android.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(ExperienceShareRoomKeyUserSelectFragment experienceShareRoomKeyUserSelectFragment) {
            c(experienceShareRoomKeyUserSelectFragment);
        }

        private C2268n0(C2186a c2186a, C2238h0 c2238h0, ExperienceShareRoomKeyUserSelectFragment experienceShareRoomKeyUserSelectFragment) {
            this.c = this;
            this.a = c2186a;
            this.b = c2238h0;
        }
    }

    /* JADX INFO: renamed from: y7.c$n1, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class C2269n1 implements W6.a {
        private final C2186a a;

        @Override // dagger.android.a.InterfaceC0080a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public W6 a(OnlineCheckInActivity onlineCheckInActivity) {
            g.b(onlineCheckInActivity);
            return new C2273o1(this.a, new C1672d4(), onlineCheckInActivity);
        }

        private C2269n1(C2186a c2186a) {
            this.a = c2186a;
        }
    }

    /* JADX INFO: renamed from: y7.c$n2, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class C2270n2 implements InterfaceC1700g5.a {
        private final C2186a a;
        private final Y1 b;

        @Override // dagger.android.a.InterfaceC0080a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public InterfaceC1700g5 a(PremierAccessSelectChildSeatFragment premierAccessSelectChildSeatFragment) {
            g.b(premierAccessSelectChildSeatFragment);
            return new C2274o2(this.a, this.b, premierAccessSelectChildSeatFragment);
        }

        private C2270n2(C2186a c2186a, Y1 y1) {
            this.a = c2186a;
            this.b = y1;
        }
    }

    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class n3 implements InterfaceC1692f6 {
        private final C2186a a;
        private final Q2 b;
        private final n3 c;

        /* JADX WARN: Multi-variable type inference failed */
        private StandbyPassFacilityDetailFragment c(StandbyPassFacilityDetailFragment standbyPassFacilityDetailFragment) {
            p012e7.c.a(standbyPassFacilityDetailFragment, this.b.m());
            N8.f.a(standbyPassFacilityDetailFragment, (FacilityDetailScreenStore) this.b.t.get());
            e9.U.a(standbyPassFacilityDetailFragment, (x8.v3) this.b.p.get());
            e9.U.d(standbyPassFacilityDetailFragment, (RefactoredFastPassScreenStore) this.b.n.get());
            e9.U.b(standbyPassFacilityDetailFragment, (d) this.a.V.get());
            e9.U.c(standbyPassFacilityDetailFragment, (p069w7.U) this.a.k1.get());
            return standbyPassFacilityDetailFragment;
        }

        @Override // dagger.android.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(StandbyPassFacilityDetailFragment standbyPassFacilityDetailFragment) {
            c(standbyPassFacilityDetailFragment);
        }

        private n3(C2186a c2186a, Q2 q2, StandbyPassFacilityDetailFragment standbyPassFacilityDetailFragment) {
            this.c = this;
            this.a = c2186a;
            this.b = q2;
        }
    }

    /* JADX INFO: renamed from: y7.c$o, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class C2271o implements InterfaceC1871z6 {
        private final C2186a a;
        private final C2271o b;
        private h<androidx.lifecycle.I> c;
        private h<BrazeRoutingActivity> d;
        private h e;
        private h<androidx.lifecycle.K.b> f;
        private h<x8.o> g;

        private void b(jp.tokyodisneyresort.portalapp.di.modules.H0 h0, BrazeRoutingActivity brazeRoutingActivity) {
            this.c = p015f7.c.c(jp.tokyodisneyresort.portalapp.di.modules.J0.a(h0, this.a.V));
            this.d = e.a(brazeRoutingActivity);
            f fVarB = f.b(2).c(BaseScreenStore.class, this.a.W).c(x8.o.class, this.c).b();
            this.e = fVarB;
            jp.tokyodisneyresort.portalapp.di.modules.B0 b0A = jp.tokyodisneyresort.portalapp.di.modules.B0.a(fVarB);
            this.f = b0A;
            this.g = p015f7.c.c(jp.tokyodisneyresort.portalapp.di.modules.I0.a(h0, this.d, b0A));
        }

        /* JADX WARN: Multi-variable type inference failed */
        private BrazeRoutingActivity d(BrazeRoutingActivity brazeRoutingActivity) {
            r0.m(brazeRoutingActivity, f());
            r0.f(brazeRoutingActivity, this.a.u1());
            r0.a(brazeRoutingActivity, (d) this.a.V.get());
            r0.k(brazeRoutingActivity, (NewsStoreWrapper) this.a.N0.get());
            r0.i(brazeRoutingActivity, (x8.R2) this.a.Q0.get());
            r0.j(brazeRoutingActivity, (q) this.a.R0.get());
            r0.d(brazeRoutingActivity, (BaseFastPassStoreWrapper) this.a.S0.get());
            r0.b(brazeRoutingActivity, (x8.d) this.a.e1.get());
            r0.c(brazeRoutingActivity, (q) this.a.f1.get());
            r0.e(brazeRoutingActivity, this.a.u1());
            r0.h(brazeRoutingActivity, (LocationStoreWrapper) this.a.g1.get());
            r0.l(brazeRoutingActivity, (UserStoreWrapper) this.a.h1.get());
            r0.g(brazeRoutingActivity, (p069w7.U) this.a.k1.get());
            y9.l.b(brazeRoutingActivity, (d) this.a.V.get());
            y9.l.c(brazeRoutingActivity, this.g.get());
            y9.l.a(brazeRoutingActivity, (x8.g) this.a.x2.get());
            return brazeRoutingActivity;
        }

        private Map<Class<? extends androidx.lifecycle.I>, b<androidx.lifecycle.I>> e() {
            return AbstractC1926u.n(BaseScreenStore.class, this.a.W, x8.o.class, this.c);
        }

        private androidx.lifecycle.K.b f() {
            return jp.tokyodisneyresort.portalapp.di.modules.B0.c(e());
        }

        @Override // dagger.android.a
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void a(BrazeRoutingActivity brazeRoutingActivity) {
            d(brazeRoutingActivity);
        }

        private C2271o(C2186a c2186a, jp.tokyodisneyresort.portalapp.di.modules.H0 h0, BrazeRoutingActivity brazeRoutingActivity) {
            this.b = this;
            this.a = c2186a;
            b(h0, brazeRoutingActivity);
        }
    }

    /* JADX INFO: renamed from: y7.c$o0, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class C2272o0 implements H6.a {
        private final C2186a a;

        @Override // dagger.android.a.InterfaceC0080a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public H6 a(FacilityDetailActivity facilityDetailActivity) {
            g.b(facilityDetailActivity);
            return new C2276p0(this.a, new jp.tokyodisneyresort.portalapp.di.modules.B1(), facilityDetailActivity);
        }

        private C2272o0(C2186a c2186a) {
            this.a = c2186a;
        }
    }

    /* JADX INFO: renamed from: y7.c$o1, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class C2273o1 implements W6 {
        private final C2186a a;
        private final C2273o1 b;
        private p015f7.h<androidx.lifecycle.I> c;
        private p015f7.h<InterfaceC1681e4.a> d;
        private p015f7.h<InterfaceC1708h4.a> e;
        private p015f7.h<InterfaceC1699g4.a> f;
        private p015f7.h<InterfaceC1726j4.a> g;
        private p015f7.h<InterfaceC1753m4.a> h;
        private p015f7.h<InterfaceC1717i4.a> i;
        private p015f7.h<InterfaceC1690f4.a> j;
        private p015f7.h<InterfaceC1735k4.a> k;
        private p015f7.h<InterfaceC1744l4.a> l;
        private p015f7.h<InterfaceC1762n4.a> m;
        private p015f7.h<OnlineCheckInActivity> n;
        private p015f7.h o;
        private p015f7.h<androidx.lifecycle.K.b> p;
        private p015f7.h<OnlineCheckInScreenStore> q;

        /* JADX INFO: renamed from: y7.c$o1$a */
        /* JADX INFO: compiled from: DaggerApplicationComponent.java */
        class a implements p015f7.h<InterfaceC1762n4.a> {
            a() {
            }

            @Override // p042o7.b
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public InterfaceC1762n4.a get() {
                return new G3(C2273o1.this.a, C2273o1.this.b);
            }
        }

        /* JADX INFO: renamed from: y7.c$o1$b */
        /* JADX INFO: compiled from: DaggerApplicationComponent.java */
        class b implements p015f7.h<InterfaceC1681e4.a> {
            b() {
            }

            @Override // p042o7.b
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public InterfaceC1681e4.a get() {
                return new C2208b(C2273o1.this.a, C2273o1.this.b);
            }
        }

        /* JADX INFO: renamed from: y7.c$o1$c, reason: collision with other inner class name */
        /* JADX INFO: compiled from: DaggerApplicationComponent.java */
        class C0134c implements p015f7.h<InterfaceC1708h4.a> {
            C0134c() {
            }

            @Override // p042o7.b
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public InterfaceC1708h4.a get() {
                return new C0(C2273o1.this.a, C2273o1.this.b);
            }
        }

        /* JADX INFO: renamed from: y7.c$o1$d */
        /* JADX INFO: compiled from: DaggerApplicationComponent.java */
        class d implements p015f7.h<InterfaceC1699g4.a> {
            d() {
            }

            @Override // p042o7.b
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public InterfaceC1699g4.a get() {
                return new C2295u(C2273o1.this.a, C2273o1.this.b);
            }
        }

        /* JADX INFO: renamed from: y7.c$o1$e */
        /* JADX INFO: compiled from: DaggerApplicationComponent.java */
        class e implements p015f7.h<InterfaceC1726j4.a> {
            e() {
            }

            @Override // p042o7.b
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public InterfaceC1726j4.a get() {
                return new C2277p1(C2273o1.this.a, C2273o1.this.b);
            }
        }

        /* JADX INFO: renamed from: y7.c$o1$f */
        /* JADX INFO: compiled from: DaggerApplicationComponent.java */
        class f implements p015f7.h<InterfaceC1753m4.a> {
            f() {
            }

            @Override // p042o7.b
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public InterfaceC1753m4.a get() {
                return new C2236g3(C2273o1.this.a, C2273o1.this.b);
            }
        }

        /* JADX INFO: renamed from: y7.c$o1$g */
        /* JADX INFO: compiled from: DaggerApplicationComponent.java */
        class g implements p015f7.h<InterfaceC1717i4.a> {
            g() {
            }

            @Override // p042o7.b
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public InterfaceC1717i4.a get() {
                return new U0(C2273o1.this.a, C2273o1.this.b);
            }
        }

        /* JADX INFO: renamed from: y7.c$o1$h */
        /* JADX INFO: compiled from: DaggerApplicationComponent.java */
        class h implements p015f7.h<InterfaceC1690f4.a> {
            h() {
            }

            @Override // p042o7.b
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public InterfaceC1690f4.a get() {
                return new C2217d(C2273o1.this.a, C2273o1.this.b);
            }
        }

        /* JADX INFO: renamed from: y7.c$o1$i */
        /* JADX INFO: compiled from: DaggerApplicationComponent.java */
        class i implements p015f7.h<InterfaceC1735k4.a> {
            i() {
            }

            @Override // p042o7.b
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public InterfaceC1735k4.a get() {
                return new C2285r1(C2273o1.this.a, C2273o1.this.b);
            }
        }

        /* JADX INFO: renamed from: y7.c$o1$j */
        /* JADX INFO: compiled from: DaggerApplicationComponent.java */
        class j implements p015f7.h<InterfaceC1744l4.a> {
            j() {
            }

            @Override // p042o7.b
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public InterfaceC1744l4.a get() {
                return new C2293t1(C2273o1.this.a, C2273o1.this.b);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public DispatchingAndroidInjector<Object> f() {
            return dagger.android.b.a(j(), AbstractC1926u.l());
        }

        private void g(C1672d4 c1672d4, OnlineCheckInActivity onlineCheckInActivity) {
            this.c = C1780p4.a(c1672d4, this.a.V);
            this.d = new b();
            this.e = new C0134c();
            this.f = new d();
            this.g = new e();
            this.h = new f();
            this.i = new g();
            this.j = new h();
            this.k = new i();
            this.l = new j();
            this.m = new a();
            this.n = p015f7.e.a(onlineCheckInActivity);
            p015f7.f fVarB = p015f7.f.b(2).c(BaseScreenStore.class, this.a.W).c(OnlineCheckInScreenStore.class, this.c).b();
            this.o = fVarB;
            jp.tokyodisneyresort.portalapp.di.modules.B0 b0A = jp.tokyodisneyresort.portalapp.di.modules.B0.a(fVarB);
            this.p = b0A;
            this.q = p015f7.c.c(C1771o4.a(c1672d4, this.n, b0A));
        }

        /* JADX WARN: Multi-variable type inference failed */
        private OnlineCheckInActivity i(OnlineCheckInActivity onlineCheckInActivity) {
            r0.m(onlineCheckInActivity, l());
            r0.f(onlineCheckInActivity, this.a.u1());
            r0.a(onlineCheckInActivity, (w8.d) this.a.V.get());
            r0.k(onlineCheckInActivity, (NewsStoreWrapper) this.a.N0.get());
            r0.i(onlineCheckInActivity, (x8.R2) this.a.Q0.get());
            r0.j(onlineCheckInActivity, (q) this.a.R0.get());
            r0.d(onlineCheckInActivity, (BaseFastPassStoreWrapper) this.a.S0.get());
            r0.b(onlineCheckInActivity, (x8.d) this.a.e1.get());
            r0.c(onlineCheckInActivity, (q) this.a.f1.get());
            r0.e(onlineCheckInActivity, this.a.u1());
            r0.h(onlineCheckInActivity, (LocationStoreWrapper) this.a.g1.get());
            r0.l(onlineCheckInActivity, (UserStoreWrapper) this.a.h1.get());
            r0.g(onlineCheckInActivity, (p069w7.U) this.a.k1.get());
            C9.g.b(onlineCheckInActivity, f());
            C9.g.a(onlineCheckInActivity, (w8.d) this.a.V.get());
            C9.g.d(onlineCheckInActivity, this.q.get());
            C9.g.c(onlineCheckInActivity, (x8.X2) this.a.p2.get());
            return onlineCheckInActivity;
        }

        private Map<Class<?>, p042o7.b<dagger.android.a.InterfaceC0080a<?>>> j() {
            return AbstractC1926u.b(55).f(DebugSettingsActivity.class, this.a.c).f(MainActivity.class, this.a.d).f(LoginActivity.class, this.a.e).f(LoginOneIDActivity.class, this.a.f).f(AvatarSelectActivity.class, this.a.g).f(TicketDetailActivity.class, this.a.h).f(ParkInformationActivity.class, this.a.i).f(NewsListActivity.class, this.a.j).f(PhotoKeyActivity.class, this.a.k).f(PhotoActivity.class, this.a.l).f(PhotoMapActivity.class, this.a.m).f(TicketQRScanActivity.class, this.a.n).f(EntryRequestActivity.class, this.a.o).f(EntryRequestInfoActivity.class, this.a.p).f(RefactoredFastPassActivity.class, this.a.q).f(PriorityPassActivity.class, this.a.r).f(OnlineCheckInActivity.class, this.a.s).f(PushLoadingActivity.class, this.a.t).f(DetailActivity.class, this.a.u).f(DetailMapActivity.class, this.a.v).f(FacilityDetailActivity.class, this.a.w).f(ExperienceShareActivity.class, this.a.x).f(FutureMultiAssignActivity.class, this.a.y).f(TpsTicketSelectActivity.class, this.a.z).f(NicknameChangeActivity.class, this.a.A).f(NewsDetailActivity.class, this.a.B).f(TpsWebViewActivity.class, this.a.C).f(Tvc2WebViewActivity.class, this.a.D).f(UserSettingsActivity.class, this.a.E).f(M8.b.class, this.a.F).f(PurchaseHistoryActivity.class, this.a.G).f(PremierAccessActivity.class, this.a.H).f(RecommendFoodsDetailActivity.class, this.a.I).f(MobileOrderWebViewActivity.class, this.a.J).f(MobileOrderConflictActivity.class, this.a.K).f(MobileOrderTicketSelectActivity.class, this.a.L).f(MessageDetailActivity.class, this.a.M).f(MessageListActivity.class, this.a.N).f(FunderfulQRScanActivity.class, this.a.O).f(SpotLightDetailActivity.class, this.a.P).f(UseDateSelectActivity.class, this.a.Q).f(NotificationSettingsActivity.class, this.a.R).f(BrazeRoutingActivity.class, this.a.S).f(GoodsBarcodeScanActivity.class, this.a.T).f(JoinGroupIdActivity.class, this.a.U).f(AssignFragment.class, this.d).f(HowToUseOnlineCheckInFragment.class, this.e).f(CheckInFragment.class, this.f).f(OnlineCheckInGuideFragment.class, this.g).f(SmartKeyFragment.class, this.h).f(MinimumAttendFragment.class, this.i).f(AttentionFragment.class, this.j).f(OnlineCheckInInformationFragment.class, this.k).f(OnlineCheckInNoticeFragment.class, this.l).f(UnLockTutorialFragment.class, this.m).a();
        }

        private Map<Class<? extends androidx.lifecycle.I>, p042o7.b<androidx.lifecycle.I>> k() {
            return AbstractC1926u.n(BaseScreenStore.class, this.a.W, OnlineCheckInScreenStore.class, this.c);
        }

        private androidx.lifecycle.K.b l() {
            return jp.tokyodisneyresort.portalapp.di.modules.B0.c(k());
        }

        @Override // dagger.android.a
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public void a(OnlineCheckInActivity onlineCheckInActivity) {
            i(onlineCheckInActivity);
        }

        private C2273o1(C2186a c2186a, C1672d4 c1672d4, OnlineCheckInActivity onlineCheckInActivity) {
            this.b = this;
            this.a = c2186a;
            g(c1672d4, onlineCheckInActivity);
        }
    }

    /* JADX INFO: renamed from: y7.c$o2, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class C2274o2 implements InterfaceC1700g5 {
        private final C2186a a;
        private final Y1 b;
        private final C2274o2 c;

        /* JADX WARN: Multi-variable type inference failed */
        private PremierAccessSelectChildSeatFragment c(PremierAccessSelectChildSeatFragment premierAccessSelectChildSeatFragment) {
            p012e7.c.a(premierAccessSelectChildSeatFragment, this.b.n());
            j1.b(premierAccessSelectChildSeatFragment, (d) this.b.c.get());
            j1.d(premierAccessSelectChildSeatFragment, (PremierAccessScreenStore) this.b.v.get());
            j1.a(premierAccessSelectChildSeatFragment, (x8.o3) this.b.r.get());
            j1.c(premierAccessSelectChildSeatFragment, (p069w7.U) this.a.k1.get());
            return premierAccessSelectChildSeatFragment;
        }

        @Override // dagger.android.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(PremierAccessSelectChildSeatFragment premierAccessSelectChildSeatFragment) {
            c(premierAccessSelectChildSeatFragment);
        }

        private C2274o2(C2186a c2186a, Y1 y1, PremierAccessSelectChildSeatFragment premierAccessSelectChildSeatFragment) {
            this.c = this;
            this.a = c2186a;
            this.b = y1;
        }
    }

    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class o3 implements InterfaceC1656b6.a {
        private final C2186a a;
        private final Q2 b;

        @Override // dagger.android.a.InterfaceC0080a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public InterfaceC1656b6 a(StandbyPassFacilitySelectFragment standbyPassFacilitySelectFragment) {
            g.b(standbyPassFacilitySelectFragment);
            return new p3(this.a, this.b, standbyPassFacilitySelectFragment);
        }

        private o3(C2186a c2186a, Q2 q2) {
            this.a = c2186a;
            this.b = q2;
        }
    }

    /* JADX INFO: renamed from: y7.c$p, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    public static final class C2275p {
        private C1677e0 a;

        public C2275p a(C1677e0 c1677e0) {
            this.a = (C1677e0) g.b(c1677e0);
            return this;
        }

        public a b() {
            g.a(this.a, C1677e0.class);
            return new C2186a(this.a);
        }

        private C2275p() {
        }
    }

    /* JADX INFO: renamed from: y7.c$p0, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class C2276p0 implements H6 {
        private final C2186a a;
        private final C2276p0 b;
        private h<androidx.lifecycle.I> c;
        private h<jp.tokyodisneyresort.portalapp.di.modules.C1.a> d;
        private h<jp.tokyodisneyresort.portalapp.di.modules.D1.a> e;
        private h<jp.tokyodisneyresort.portalapp.di.modules.E1.a> f;
        private h<jp.tokyodisneyresort.portalapp.di.modules.F1.a> g;
        private h<jp.tokyodisneyresort.portalapp.di.modules.H1.a> h;
        private h<jp.tokyodisneyresort.portalapp.di.modules.G1.a> i;
        private h<jp.tokyodisneyresort.portalapp.di.modules.I1.a> j;
        private h<FacilityDetailActivity> k;
        private h l;
        private h<androidx.lifecycle.K.b> m;
        private h<FacilityDetailCommonScreenStore> n;
        private h<x8.W> o;

        /* JADX INFO: renamed from: y7.c$p0$a */
        /* JADX INFO: compiled from: DaggerApplicationComponent.java */
        class a implements h<jp.tokyodisneyresort.portalapp.di.modules.C1.a> {
            a() {
            }

            @Override // p042o7.b
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public jp.tokyodisneyresort.portalapp.di.modules.C1.a get() {
                return new C2227f(C2276p0.this.a, C2276p0.this.b);
            }
        }

        /* JADX INFO: renamed from: y7.c$p0$b */
        /* JADX INFO: compiled from: DaggerApplicationComponent.java */
        class b implements h<jp.tokyodisneyresort.portalapp.di.modules.D1.a> {
            b() {
            }

            @Override // p042o7.b
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public jp.tokyodisneyresort.portalapp.di.modules.D1.a get() {
                return new K(C2276p0.this.a, C2276p0.this.b);
            }
        }

        /* JADX INFO: renamed from: y7.c$p0$c, reason: collision with other inner class name */
        /* JADX INFO: compiled from: DaggerApplicationComponent.java */
        class C0135c implements h<jp.tokyodisneyresort.portalapp.di.modules.E1.a> {
            C0135c() {
            }

            @Override // p042o7.b
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public jp.tokyodisneyresort.portalapp.di.modules.E1.a get() {
                return new A0(C2276p0.this.a, C2276p0.this.b);
            }
        }

        /* JADX INFO: renamed from: y7.c$p0$d */
        /* JADX INFO: compiled from: DaggerApplicationComponent.java */
        class d implements h<jp.tokyodisneyresort.portalapp.di.modules.F1.a> {
            d() {
            }

            @Override // p042o7.b
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public jp.tokyodisneyresort.portalapp.di.modules.F1.a get() {
                return new Y2(C2276p0.this.a, C2276p0.this.b);
            }
        }

        /* JADX INFO: renamed from: y7.c$p0$e */
        /* JADX INFO: compiled from: DaggerApplicationComponent.java */
        class e implements h<jp.tokyodisneyresort.portalapp.di.modules.H1.a> {
            e() {
            }

            @Override // p042o7.b
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public jp.tokyodisneyresort.portalapp.di.modules.H1.a get() {
                return new C2226e3(C2276p0.this.a, C2276p0.this.b);
            }
        }

        /* JADX INFO: renamed from: y7.c$p0$f */
        /* JADX INFO: compiled from: DaggerApplicationComponent.java */
        class f implements h<jp.tokyodisneyresort.portalapp.di.modules.G1.a> {
            f() {
            }

            @Override // p042o7.b
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public jp.tokyodisneyresort.portalapp.di.modules.G1.a get() {
                return new C2216c3(C2276p0.this.a, C2276p0.this.b);
            }
        }

        /* JADX INFO: renamed from: y7.c$p0$g */
        /* JADX INFO: compiled from: DaggerApplicationComponent.java */
        class g implements h<jp.tokyodisneyresort.portalapp.di.modules.I1.a> {
            g() {
            }

            @Override // p042o7.b
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public jp.tokyodisneyresort.portalapp.di.modules.I1.a get() {
                return new C2246i3(C2276p0.this.a, C2276p0.this.b);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public DispatchingAndroidInjector<Object> g() {
            return dagger.android.b.a(k(), AbstractC1926u.l());
        }

        private void h(jp.tokyodisneyresort.portalapp.di.modules.B1 b1, FacilityDetailActivity facilityDetailActivity) {
            this.c = p015f7.c.c(jp.tokyodisneyresort.portalapp.di.modules.L1.a(b1, this.a.V));
            this.d = new a();
            this.e = new b();
            this.f = new C0135c();
            this.g = new d();
            this.h = new e();
            this.i = new f();
            this.j = new g();
            this.k = p015f7.e.a(facilityDetailActivity);
            p015f7.f fVarB = p015f7.f.b(2).c(BaseScreenStore.class, this.a.W).c(FacilityDetailCommonScreenStore.class, this.c).b();
            this.l = fVarB;
            jp.tokyodisneyresort.portalapp.di.modules.B0 b0A = jp.tokyodisneyresort.portalapp.di.modules.B0.a(fVarB);
            this.m = b0A;
            this.n = p015f7.c.c(jp.tokyodisneyresort.portalapp.di.modules.K1.a(b1, this.k, b0A));
            this.o = p015f7.c.c(jp.tokyodisneyresort.portalapp.di.modules.J1.a(b1, this.a.I0, this.a.v0));
        }

        /* JADX WARN: Multi-variable type inference failed */
        private FacilityDetailActivity j(FacilityDetailActivity facilityDetailActivity) {
            r0.m(facilityDetailActivity, m());
            r0.f(facilityDetailActivity, this.a.u1());
            r0.a(facilityDetailActivity, (w8.d) this.a.V.get());
            r0.k(facilityDetailActivity, (NewsStoreWrapper) this.a.N0.get());
            r0.i(facilityDetailActivity, (x8.R2) this.a.Q0.get());
            r0.j(facilityDetailActivity, (q) this.a.R0.get());
            r0.d(facilityDetailActivity, (BaseFastPassStoreWrapper) this.a.S0.get());
            r0.b(facilityDetailActivity, (x8.d) this.a.e1.get());
            r0.c(facilityDetailActivity, (q) this.a.f1.get());
            r0.e(facilityDetailActivity, this.a.u1());
            r0.h(facilityDetailActivity, (LocationStoreWrapper) this.a.g1.get());
            r0.l(facilityDetailActivity, (UserStoreWrapper) this.a.h1.get());
            r0.g(facilityDetailActivity, (p069w7.U) this.a.k1.get());
            V8.l.a(facilityDetailActivity, g());
            return facilityDetailActivity;
        }

        private Map<Class<?>, p042o7.b<dagger.android.a.InterfaceC0080a<?>>> k() {
            return AbstractC1926u.b(52).f(DebugSettingsActivity.class, this.a.c).f(MainActivity.class, this.a.d).f(LoginActivity.class, this.a.e).f(LoginOneIDActivity.class, this.a.f).f(AvatarSelectActivity.class, this.a.g).f(TicketDetailActivity.class, this.a.h).f(ParkInformationActivity.class, this.a.i).f(NewsListActivity.class, this.a.j).f(PhotoKeyActivity.class, this.a.k).f(PhotoActivity.class, this.a.l).f(PhotoMapActivity.class, this.a.m).f(TicketQRScanActivity.class, this.a.n).f(EntryRequestActivity.class, this.a.o).f(EntryRequestInfoActivity.class, this.a.p).f(RefactoredFastPassActivity.class, this.a.q).f(PriorityPassActivity.class, this.a.r).f(OnlineCheckInActivity.class, this.a.s).f(PushLoadingActivity.class, this.a.t).f(DetailActivity.class, this.a.u).f(DetailMapActivity.class, this.a.v).f(FacilityDetailActivity.class, this.a.w).f(ExperienceShareActivity.class, this.a.x).f(FutureMultiAssignActivity.class, this.a.y).f(TpsTicketSelectActivity.class, this.a.z).f(NicknameChangeActivity.class, this.a.A).f(NewsDetailActivity.class, this.a.B).f(TpsWebViewActivity.class, this.a.C).f(Tvc2WebViewActivity.class, this.a.D).f(UserSettingsActivity.class, this.a.E).f(M8.b.class, this.a.F).f(PurchaseHistoryActivity.class, this.a.G).f(PremierAccessActivity.class, this.a.H).f(RecommendFoodsDetailActivity.class, this.a.I).f(MobileOrderWebViewActivity.class, this.a.J).f(MobileOrderConflictActivity.class, this.a.K).f(MobileOrderTicketSelectActivity.class, this.a.L).f(MessageDetailActivity.class, this.a.M).f(MessageListActivity.class, this.a.N).f(FunderfulQRScanActivity.class, this.a.O).f(SpotLightDetailActivity.class, this.a.P).f(UseDateSelectActivity.class, this.a.Q).f(NotificationSettingsActivity.class, this.a.R).f(BrazeRoutingActivity.class, this.a.S).f(GoodsBarcodeScanActivity.class, this.a.T).f(JoinGroupIdActivity.class, this.a.U).f(AttractionDetailFragment.class, this.d).f(EntertainmentDetailFragment.class, this.e).f(GreetingDetailFragment.class, this.f).f(RestaurantDetailFragment.class, this.g).f(ShopDetailFragment.class, this.h).f(ServiceDetailFragment.class, this.i).f(SnapPhotoDetailFragment.class, this.j).a();
        }

        private Map<Class<? extends androidx.lifecycle.I>, p042o7.b<androidx.lifecycle.I>> l() {
            return AbstractC1926u.n(BaseScreenStore.class, this.a.W, FacilityDetailCommonScreenStore.class, this.c);
        }

        private androidx.lifecycle.K.b m() {
            return jp.tokyodisneyresort.portalapp.di.modules.B0.c(l());
        }

        @Override // dagger.android.a
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public void a(FacilityDetailActivity facilityDetailActivity) {
            j(facilityDetailActivity);
        }

        private C2276p0(C2186a c2186a, jp.tokyodisneyresort.portalapp.di.modules.B1 b1, FacilityDetailActivity facilityDetailActivity) {
            this.b = this;
            this.a = c2186a;
            h(b1, facilityDetailActivity);
        }
    }

    /* JADX INFO: renamed from: y7.c$p1, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class C2277p1 implements InterfaceC1726j4.a {
        private final C2186a a;
        private final C2273o1 b;

        @Override // dagger.android.a.InterfaceC0080a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public InterfaceC1726j4 a(OnlineCheckInGuideFragment onlineCheckInGuideFragment) {
            g.b(onlineCheckInGuideFragment);
            return new C2281q1(this.a, this.b, onlineCheckInGuideFragment);
        }

        private C2277p1(C2186a c2186a, C2273o1 c2273o1) {
            this.a = c2186a;
            this.b = c2273o1;
        }
    }

    /* JADX INFO: renamed from: y7.c$p2, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class C2278p2 implements InterfaceC1754m5.a {
        private final C2186a a;
        private final Y1 b;

        @Override // dagger.android.a.InterfaceC0080a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public InterfaceC1754m5 a(PremierAccessSelectDurationFragment premierAccessSelectDurationFragment) {
            g.b(premierAccessSelectDurationFragment);
            return new C2282q2(this.a, this.b, premierAccessSelectDurationFragment);
        }

        private C2278p2(C2186a c2186a, Y1 y1) {
            this.a = c2186a;
            this.b = y1;
        }
    }

    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class p3 implements InterfaceC1656b6 {
        private final C2186a a;
        private final Q2 b;
        private final p3 c;

        /* JADX WARN: Multi-variable type inference failed */
        private StandbyPassFacilitySelectFragment c(StandbyPassFacilitySelectFragment standbyPassFacilitySelectFragment) {
            p012e7.c.a(standbyPassFacilitySelectFragment, this.b.m());
            l.a(standbyPassFacilitySelectFragment, (FacilitySelectScreenStore) this.b.s.get());
            e9.Z.a(standbyPassFacilitySelectFragment, (x8.v3) this.b.p.get());
            e9.Z.d(standbyPassFacilitySelectFragment, (RefactoredFastPassScreenStore) this.b.n.get());
            e9.Z.b(standbyPassFacilitySelectFragment, (d) this.a.V.get());
            e9.Z.c(standbyPassFacilitySelectFragment, (p069w7.U) this.a.k1.get());
            return standbyPassFacilitySelectFragment;
        }

        @Override // dagger.android.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(StandbyPassFacilitySelectFragment standbyPassFacilitySelectFragment) {
            c(standbyPassFacilitySelectFragment);
        }

        private p3(C2186a c2186a, Q2 q2, StandbyPassFacilitySelectFragment standbyPassFacilitySelectFragment) {
            this.c = this;
            this.a = c2186a;
            this.b = q2;
        }
    }

    /* JADX INFO: renamed from: y7.c$q, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class C2279q implements A6.a {
        private final C2186a a;

        @Override // dagger.android.a.InterfaceC0080a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public A6 a(M8.b bVar) {
            g.b(bVar);
            return new C2283r(this.a, bVar);
        }

        private C2279q(C2186a c2186a) {
            this.a = c2186a;
        }
    }

    /* JADX INFO: renamed from: y7.c$q0, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class C2280q0 implements f {
        private final C2186a a;
        private final C2280q0 b;
        private h<FastPassCancelScreenStoreWrapper> c;
        private h<e0> d;
        private h<q<D8.g>> e;

        private void b(jp.tokyodisneyresort.portalapp.di.modules.M1 m1) {
            this.c = p015f7.c.c(jp.tokyodisneyresort.portalapp.di.modules.P1.a(m1));
            this.d = p015f7.c.c(jp.tokyodisneyresort.portalapp.di.modules.O1.a(m1, this.a.Z0, this.a.n2));
            this.e = p015f7.c.c(jp.tokyodisneyresort.portalapp.di.modules.N1.a(m1, this.c));
        }

        /* JADX WARN: Multi-variable type inference failed */
        private FastPassCancelActivity c(FastPassCancelActivity fastPassCancelActivity) {
            r0.m(fastPassCancelActivity, this.a.L1());
            r0.f(fastPassCancelActivity, this.a.u1());
            r0.a(fastPassCancelActivity, (d) this.a.V.get());
            r0.k(fastPassCancelActivity, (NewsStoreWrapper) this.a.N0.get());
            r0.i(fastPassCancelActivity, (x8.R2) this.a.Q0.get());
            r0.j(fastPassCancelActivity, (q) this.a.R0.get());
            r0.d(fastPassCancelActivity, (BaseFastPassStoreWrapper) this.a.S0.get());
            r0.b(fastPassCancelActivity, (x8.d) this.a.e1.get());
            r0.c(fastPassCancelActivity, (q) this.a.f1.get());
            r0.e(fastPassCancelActivity, this.a.u1());
            r0.h(fastPassCancelActivity, (LocationStoreWrapper) this.a.g1.get());
            r0.l(fastPassCancelActivity, (UserStoreWrapper) this.a.h1.get());
            r0.g(fastPassCancelActivity, (p069w7.U) this.a.k1.get());
            d9.u.c(fastPassCancelActivity, this.c.get());
            d9.u.a(fastPassCancelActivity, this.d.get());
            d9.u.b(fastPassCancelActivity, this.e.get());
            return fastPassCancelActivity;
        }

        @Override // p077y7.f
        public void a(FastPassCancelActivity fastPassCancelActivity) {
            c(fastPassCancelActivity);
        }

        private C2280q0(C2186a c2186a, jp.tokyodisneyresort.portalapp.di.modules.M1 m1) {
            this.b = this;
            this.a = c2186a;
            b(m1);
        }
    }

    /* JADX INFO: renamed from: y7.c$q1, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class C2281q1 implements InterfaceC1726j4 {
        private final C2186a a;
        private final C2273o1 b;
        private final C2281q1 c;

        private OnlineCheckInGuideFragment c(OnlineCheckInGuideFragment onlineCheckInGuideFragment) {
            p012e7.c.a(onlineCheckInGuideFragment, this.b.f());
            I9.f.a(onlineCheckInGuideFragment, (d) this.a.V.get());
            I9.f.c(onlineCheckInGuideFragment, (OnlineCheckInScreenStore) this.b.q.get());
            I9.f.b(onlineCheckInGuideFragment, (x8.X2) this.a.p2.get());
            return onlineCheckInGuideFragment;
        }

        @Override // dagger.android.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(OnlineCheckInGuideFragment onlineCheckInGuideFragment) {
            c(onlineCheckInGuideFragment);
        }

        private C2281q1(C2186a c2186a, C2273o1 c2273o1, OnlineCheckInGuideFragment onlineCheckInGuideFragment) {
            this.c = this;
            this.a = c2186a;
            this.b = c2273o1;
        }
    }

    /* JADX INFO: renamed from: y7.c$q2, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class C2282q2 implements InterfaceC1754m5 {
        private final C2186a a;
        private final Y1 b;
        private final C2282q2 c;

        /* JADX WARN: Multi-variable type inference failed */
        private PremierAccessSelectDurationFragment c(PremierAccessSelectDurationFragment premierAccessSelectDurationFragment) {
            p012e7.c.a(premierAccessSelectDurationFragment, this.b.n());
            o1.d(premierAccessSelectDurationFragment, (PremierAccessScreenStore) this.b.v.get());
            o1.a(premierAccessSelectDurationFragment, (x8.o3) this.b.r.get());
            o1.b(premierAccessSelectDurationFragment, (d) this.b.c.get());
            o1.c(premierAccessSelectDurationFragment, (p069w7.U) this.a.k1.get());
            return premierAccessSelectDurationFragment;
        }

        @Override // dagger.android.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(PremierAccessSelectDurationFragment premierAccessSelectDurationFragment) {
            c(premierAccessSelectDurationFragment);
        }

        private C2282q2(C2186a c2186a, Y1 y1, PremierAccessSelectDurationFragment premierAccessSelectDurationFragment) {
            this.c = this;
            this.a = c2186a;
            this.b = y1;
        }
    }

    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class q3 implements InterfaceC1701g6.a {
        private final C2186a a;
        private final Q2 b;

        @Override // dagger.android.a.InterfaceC0080a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public InterfaceC1701g6 a(StandbyPassTicketConfirmFragment standbyPassTicketConfirmFragment) {
            g.b(standbyPassTicketConfirmFragment);
            return new r3(this.a, this.b, standbyPassTicketConfirmFragment);
        }

        private q3(C2186a c2186a, Q2 q2) {
            this.a = c2186a;
            this.b = q2;
        }
    }

    /* JADX INFO: renamed from: y7.c$r, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class C2283r implements A6 {
        private final C2186a a;
        private final C2283r b;

        /* JADX WARN: Multi-variable type inference failed */
        private M8.b c(M8.b bVar) {
            M8.c.a(bVar, this.a.v1());
            M8.c.b(bVar, (p069w7.U) this.a.k1.get());
            return bVar;
        }

        @Override // dagger.android.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(M8.b bVar) {
            c(bVar);
        }

        private C2283r(C2186a c2186a, M8.b bVar) {
            this.b = this;
            this.a = c2186a;
        }
    }

    /* JADX INFO: renamed from: y7.c$r0, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class C2284r0 implements g {
        private final C2186a a;
        private final C2284r0 b;
        private h<FastPassDetailScreenStoreWrapper> c;
        private h<i0> d;
        private h<q<D8.i>> e;

        private void b(jp.tokyodisneyresort.portalapp.di.modules.Q1 q1) {
            this.c = p015f7.c.c(jp.tokyodisneyresort.portalapp.di.modules.T1.a(q1));
            this.d = p015f7.c.c(jp.tokyodisneyresort.portalapp.di.modules.S1.a(q1, this.a.Z0, this.a.d1, this.a.I0, this.a.n2));
            this.e = p015f7.c.c(jp.tokyodisneyresort.portalapp.di.modules.R1.a(q1, this.c));
        }

        /* JADX WARN: Multi-variable type inference failed */
        private FastPassDetailActivity c(FastPassDetailActivity fastPassDetailActivity) {
            r0.m(fastPassDetailActivity, this.a.L1());
            r0.f(fastPassDetailActivity, this.a.u1());
            r0.a(fastPassDetailActivity, (d) this.a.V.get());
            r0.k(fastPassDetailActivity, (NewsStoreWrapper) this.a.N0.get());
            r0.i(fastPassDetailActivity, (x8.R2) this.a.Q0.get());
            r0.j(fastPassDetailActivity, (q) this.a.R0.get());
            r0.d(fastPassDetailActivity, (BaseFastPassStoreWrapper) this.a.S0.get());
            r0.b(fastPassDetailActivity, (x8.d) this.a.e1.get());
            r0.c(fastPassDetailActivity, (q) this.a.f1.get());
            r0.e(fastPassDetailActivity, this.a.u1());
            r0.h(fastPassDetailActivity, (LocationStoreWrapper) this.a.g1.get());
            r0.l(fastPassDetailActivity, (UserStoreWrapper) this.a.h1.get());
            r0.g(fastPassDetailActivity, (p069w7.U) this.a.k1.get());
            d9.O.c(fastPassDetailActivity, this.c.get());
            d9.O.a(fastPassDetailActivity, this.d.get());
            d9.O.b(fastPassDetailActivity, this.e.get());
            return fastPassDetailActivity;
        }

        @Override // p077y7.g
        public void a(FastPassDetailActivity fastPassDetailActivity) {
            c(fastPassDetailActivity);
        }

        private C2284r0(C2186a c2186a, jp.tokyodisneyresort.portalapp.di.modules.Q1 q1) {
            this.b = this;
            this.a = c2186a;
            b(q1);
        }
    }

    /* JADX INFO: renamed from: y7.c$r1, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class C2285r1 implements InterfaceC1735k4.a {
        private final C2186a a;
        private final C2273o1 b;

        @Override // dagger.android.a.InterfaceC0080a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public InterfaceC1735k4 a(OnlineCheckInInformationFragment onlineCheckInInformationFragment) {
            g.b(onlineCheckInInformationFragment);
            return new C2289s1(this.a, this.b, onlineCheckInInformationFragment);
        }

        private C2285r1(C2186a c2186a, C2273o1 c2273o1) {
            this.a = c2186a;
            this.b = c2273o1;
        }
    }

    /* JADX INFO: renamed from: y7.c$r2, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class C2286r2 implements InterfaceC1763n5.a {
        private final C2186a a;
        private final Y1 b;

        @Override // dagger.android.a.InterfaceC0080a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public InterfaceC1763n5 a(PremierAccessTicketConfirmFragment premierAccessTicketConfirmFragment) {
            g.b(premierAccessTicketConfirmFragment);
            return new C2290s2(this.a, this.b, premierAccessTicketConfirmFragment);
        }

        private C2286r2(C2186a c2186a, Y1 y1) {
            this.a = c2186a;
            this.b = y1;
        }
    }

    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class r3 implements InterfaceC1701g6 {
        private final C2186a a;
        private final Q2 b;
        private final r3 c;

        /* JADX WARN: Multi-variable type inference failed */
        private StandbyPassTicketConfirmFragment c(StandbyPassTicketConfirmFragment standbyPassTicketConfirmFragment) {
            p012e7.c.a(standbyPassTicketConfirmFragment, this.b.m());
            n0.b(standbyPassTicketConfirmFragment, (d) this.a.V.get());
            n0.d(standbyPassTicketConfirmFragment, (RefactoredFastPassScreenStore) this.b.n.get());
            n0.a(standbyPassTicketConfirmFragment, (x8.v3) this.b.p.get());
            n0.c(standbyPassTicketConfirmFragment, (p069w7.U) this.a.k1.get());
            return standbyPassTicketConfirmFragment;
        }

        @Override // dagger.android.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(StandbyPassTicketConfirmFragment standbyPassTicketConfirmFragment) {
            c(standbyPassTicketConfirmFragment);
        }

        private r3(C2186a c2186a, Q2 q2, StandbyPassTicketConfirmFragment standbyPassTicketConfirmFragment) {
            this.c = this;
            this.a = c2186a;
            this.b = q2;
        }
    }

    /* JADX INFO: renamed from: y7.c$s, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class C2287s implements K4.a {
        private final C2186a a;
        private final J1 b;

        @Override // dagger.android.a.InterfaceC0080a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public K4 a(CdLabelFragment cdLabelFragment) {
            g.b(cdLabelFragment);
            return new C2291t(this.a, this.b, cdLabelFragment);
        }

        private C2287s(C2186a c2186a, J1 j1) {
            this.a = c2186a;
            this.b = j1;
        }
    }

    /* JADX INFO: renamed from: y7.c$s0, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class C2288s0 implements h {
        private final C2186a a;
        private final C2288s0 b;
        private h<FastPassInfoScreenStoreWrapper> c;
        private h<x8.t0> d;
        private h<q<D8.k>> e;

        private void b(jp.tokyodisneyresort.portalapp.di.modules.U1 u1) {
            this.c = p015f7.c.c(jp.tokyodisneyresort.portalapp.di.modules.X1.a(u1));
            this.d = p015f7.c.c(jp.tokyodisneyresort.portalapp.di.modules.W1.a(u1, this.a.Z0, this.a.d1, this.a.I0, this.a.r2));
            this.e = p015f7.c.c(jp.tokyodisneyresort.portalapp.di.modules.V1.a(u1, this.c));
        }

        /* JADX WARN: Multi-variable type inference failed */
        private FastPassInfoActivity c(FastPassInfoActivity fastPassInfoActivity) {
            r0.m(fastPassInfoActivity, this.a.L1());
            r0.f(fastPassInfoActivity, this.a.u1());
            r0.a(fastPassInfoActivity, (d) this.a.V.get());
            r0.k(fastPassInfoActivity, (NewsStoreWrapper) this.a.N0.get());
            r0.i(fastPassInfoActivity, (x8.R2) this.a.Q0.get());
            r0.j(fastPassInfoActivity, (q) this.a.R0.get());
            r0.d(fastPassInfoActivity, (BaseFastPassStoreWrapper) this.a.S0.get());
            r0.b(fastPassInfoActivity, (x8.d) this.a.e1.get());
            r0.c(fastPassInfoActivity, (q) this.a.f1.get());
            r0.e(fastPassInfoActivity, this.a.u1());
            r0.h(fastPassInfoActivity, (LocationStoreWrapper) this.a.g1.get());
            r0.l(fastPassInfoActivity, (UserStoreWrapper) this.a.h1.get());
            r0.g(fastPassInfoActivity, (p069w7.U) this.a.k1.get());
            f9.v.c(fastPassInfoActivity, this.c.get());
            f9.v.a(fastPassInfoActivity, this.d.get());
            f9.v.b(fastPassInfoActivity, this.e.get());
            return fastPassInfoActivity;
        }

        @Override // p077y7.h
        public void a(FastPassInfoActivity fastPassInfoActivity) {
            c(fastPassInfoActivity);
        }

        private C2288s0(C2186a c2186a, jp.tokyodisneyresort.portalapp.di.modules.U1 u1) {
            this.b = this;
            this.a = c2186a;
            b(u1);
        }
    }

    /* JADX INFO: renamed from: y7.c$s1, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class C2289s1 implements InterfaceC1735k4 {
        private final C2186a a;
        private final C2273o1 b;
        private final C2289s1 c;

        private OnlineCheckInInformationFragment c(OnlineCheckInInformationFragment onlineCheckInInformationFragment) {
            p012e7.c.a(onlineCheckInInformationFragment, this.b.f());
            J9.f.a(onlineCheckInInformationFragment, (d) this.a.V.get());
            J9.f.c(onlineCheckInInformationFragment, (OnlineCheckInScreenStore) this.b.q.get());
            J9.f.b(onlineCheckInInformationFragment, (x8.X2) this.a.p2.get());
            return onlineCheckInInformationFragment;
        }

        @Override // dagger.android.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(OnlineCheckInInformationFragment onlineCheckInInformationFragment) {
            c(onlineCheckInInformationFragment);
        }

        private C2289s1(C2186a c2186a, C2273o1 c2273o1, OnlineCheckInInformationFragment onlineCheckInInformationFragment) {
            this.c = this;
            this.a = c2186a;
            this.b = c2273o1;
        }
    }

    /* JADX INFO: renamed from: y7.c$s2, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class C2290s2 implements InterfaceC1763n5 {
        private final C2186a a;
        private final Y1 b;
        private final C2290s2 c;

        /* JADX WARN: Multi-variable type inference failed */
        private PremierAccessTicketConfirmFragment c(PremierAccessTicketConfirmFragment premierAccessTicketConfirmFragment) {
            p012e7.c.a(premierAccessTicketConfirmFragment, this.b.n());
            ia.D1.d(premierAccessTicketConfirmFragment, (PremierAccessScreenStore) this.b.v.get());
            ia.D1.b(premierAccessTicketConfirmFragment, (d) this.b.c.get());
            ia.D1.a(premierAccessTicketConfirmFragment, (x8.o3) this.b.r.get());
            ia.D1.c(premierAccessTicketConfirmFragment, (p069w7.U) this.a.k1.get());
            return premierAccessTicketConfirmFragment;
        }

        @Override // dagger.android.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(PremierAccessTicketConfirmFragment premierAccessTicketConfirmFragment) {
            c(premierAccessTicketConfirmFragment);
        }

        private C2290s2(C2186a c2186a, Y1 y1, PremierAccessTicketConfirmFragment premierAccessTicketConfirmFragment) {
            this.c = this;
            this.a = c2186a;
            this.b = y1;
        }
    }

    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class s3 implements InterfaceC1710h6.a {
        private final C2186a a;
        private final Q2 b;

        @Override // dagger.android.a.InterfaceC0080a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public InterfaceC1710h6 a(StandbyPassTimeSelectFragment standbyPassTimeSelectFragment) {
            g.b(standbyPassTimeSelectFragment);
            return new t3(this.a, this.b, new C1800r7(), standbyPassTimeSelectFragment);
        }

        private s3(C2186a c2186a, Q2 q2) {
            this.a = c2186a;
            this.b = q2;
        }
    }

    /* JADX INFO: renamed from: y7.c$t, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class C2291t implements K4 {
        private final C2186a a;
        private final J1 b;
        private final C2291t c;

        /* JADX WARN: Multi-variable type inference failed */
        private CdLabelFragment c(CdLabelFragment cdLabelFragment) {
            p012e7.c.a(cdLabelFragment, this.b.g());
            R9.b.b(cdLabelFragment, (PhotoScreenStore) this.b.t.get());
            R9.b.a(cdLabelFragment, (p069w7.U) this.a.k1.get());
            return cdLabelFragment;
        }

        @Override // dagger.android.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(CdLabelFragment cdLabelFragment) {
            c(cdLabelFragment);
        }

        private C2291t(C2186a c2186a, J1 j1, CdLabelFragment cdLabelFragment) {
            this.c = this;
            this.a = c2186a;
            this.b = j1;
        }
    }

    /* JADX INFO: renamed from: y7.c$t0, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class C2292t0 implements i {
        private final C2186a a;
        private final C2292t0 b;
        private h<FastPassNonStandardDetailScreenStoreWrapper> c;
        private h<x0> d;
        private h<q<D8.m>> e;

        private void b(jp.tokyodisneyresort.portalapp.di.modules.Y1 y1) {
            this.c = p015f7.c.c(C1652b2.a(y1));
            this.d = p015f7.c.c(C1643a2.a(y1, this.a.Z0, this.a.z1, this.a.I0));
            this.e = p015f7.c.c(jp.tokyodisneyresort.portalapp.di.modules.Z1.a(y1, this.c));
        }

        /* JADX WARN: Multi-variable type inference failed */
        private FastPassNonStandardDetailActivity c(FastPassNonStandardDetailActivity fastPassNonStandardDetailActivity) {
            r0.m(fastPassNonStandardDetailActivity, this.a.L1());
            r0.f(fastPassNonStandardDetailActivity, this.a.u1());
            r0.a(fastPassNonStandardDetailActivity, (d) this.a.V.get());
            r0.k(fastPassNonStandardDetailActivity, (NewsStoreWrapper) this.a.N0.get());
            r0.i(fastPassNonStandardDetailActivity, (x8.R2) this.a.Q0.get());
            r0.j(fastPassNonStandardDetailActivity, (q) this.a.R0.get());
            r0.d(fastPassNonStandardDetailActivity, (BaseFastPassStoreWrapper) this.a.S0.get());
            r0.b(fastPassNonStandardDetailActivity, (x8.d) this.a.e1.get());
            r0.c(fastPassNonStandardDetailActivity, (q) this.a.f1.get());
            r0.e(fastPassNonStandardDetailActivity, this.a.u1());
            r0.h(fastPassNonStandardDetailActivity, (LocationStoreWrapper) this.a.g1.get());
            r0.l(fastPassNonStandardDetailActivity, (UserStoreWrapper) this.a.h1.get());
            r0.g(fastPassNonStandardDetailActivity, (p069w7.U) this.a.k1.get());
            d9.h0.c(fastPassNonStandardDetailActivity, this.c.get());
            d9.h0.a(fastPassNonStandardDetailActivity, this.d.get());
            d9.h0.b(fastPassNonStandardDetailActivity, this.e.get());
            return fastPassNonStandardDetailActivity;
        }

        @Override // p077y7.i
        public void a(FastPassNonStandardDetailActivity fastPassNonStandardDetailActivity) {
            c(fastPassNonStandardDetailActivity);
        }

        private C2292t0(C2186a c2186a, jp.tokyodisneyresort.portalapp.di.modules.Y1 y1) {
            this.b = this;
            this.a = c2186a;
            b(y1);
        }
    }

    /* JADX INFO: renamed from: y7.c$t1, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class C2293t1 implements InterfaceC1744l4.a {
        private final C2186a a;
        private final C2273o1 b;

        @Override // dagger.android.a.InterfaceC0080a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public InterfaceC1744l4 a(OnlineCheckInNoticeFragment onlineCheckInNoticeFragment) {
            g.b(onlineCheckInNoticeFragment);
            return new C2297u1(this.a, this.b, onlineCheckInNoticeFragment);
        }

        private C2293t1(C2186a c2186a, C2273o1 c2273o1) {
            this.a = c2186a;
            this.b = c2273o1;
        }
    }

    /* JADX INFO: renamed from: y7.c$t2, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class C2294t2 implements InterfaceC1772o5.a {
        private final C2186a a;
        private final Y1 b;

        @Override // dagger.android.a.InterfaceC0080a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public InterfaceC1772o5 a(PremierAccessTicketSelectFragment premierAccessTicketSelectFragment) {
            g.b(premierAccessTicketSelectFragment);
            return new C2298u2(this.a, this.b, premierAccessTicketSelectFragment);
        }

        private C2294t2(C2186a c2186a, Y1 y1) {
            this.a = c2186a;
            this.b = y1;
        }
    }

    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class t3 implements InterfaceC1710h6 {
        private final C2186a a;
        private final Q2 b;
        private final t3 c;
        private h<Q8.A> d;
        private h<StandbyPassTimeSelectFragment> e;
        private h<ContentTimeSelectScreenStore> f;

        private void b(C1800r7 c1800r7, StandbyPassTimeSelectFragment standbyPassTimeSelectFragment) {
            this.d = p015f7.c.c(Q8.B.a());
            p015f7.d dVarA = e.a(standbyPassTimeSelectFragment);
            this.e = dVarA;
            this.f = p015f7.c.c(C1809s7.a(c1800r7, dVarA, this.a.o2));
        }

        /* JADX WARN: Multi-variable type inference failed */
        private StandbyPassTimeSelectFragment d(StandbyPassTimeSelectFragment standbyPassTimeSelectFragment) {
            p012e7.c.a(standbyPassTimeSelectFragment, this.b.m());
            Q8.t.a(standbyPassTimeSelectFragment, (z8.b) this.b.u.get());
            Q8.t.b(standbyPassTimeSelectFragment, (ContentTimeSelectScreenShareStore) this.b.v.get());
            Q8.t.d(standbyPassTimeSelectFragment, this.d.get());
            Q8.t.c(standbyPassTimeSelectFragment, this.f.get());
            e9.x0.a(standbyPassTimeSelectFragment, (x8.v3) this.b.p.get());
            e9.x0.b(standbyPassTimeSelectFragment, (RefactoredFastPassScreenStore) this.b.n.get());
            e9.x0.c(standbyPassTimeSelectFragment, (d) this.a.V.get());
            e9.x0.d(standbyPassTimeSelectFragment, (p069w7.U) this.a.k1.get());
            return standbyPassTimeSelectFragment;
        }

        @Override // dagger.android.a
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void a(StandbyPassTimeSelectFragment standbyPassTimeSelectFragment) {
            d(standbyPassTimeSelectFragment);
        }

        private t3(C2186a c2186a, Q2 q2, C1800r7 c1800r7, StandbyPassTimeSelectFragment standbyPassTimeSelectFragment) {
            this.c = this;
            this.a = c2186a;
            this.b = q2;
            b(c1800r7, standbyPassTimeSelectFragment);
        }
    }

    /* JADX INFO: renamed from: y7.c$u, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class C2295u implements InterfaceC1699g4.a {
        private final C2186a a;
        private final C2273o1 b;

        @Override // dagger.android.a.InterfaceC0080a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public InterfaceC1699g4 a(CheckInFragment checkInFragment) {
            g.b(checkInFragment);
            return new C2299v(this.a, this.b, checkInFragment);
        }

        private C2295u(C2186a c2186a, C2273o1 c2273o1) {
            this.a = c2186a;
            this.b = c2273o1;
        }
    }

    /* JADX INFO: renamed from: y7.c$u0, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class C2296u0 implements J6.a {
        private final C2186a a;

        @Override // dagger.android.a.InterfaceC0080a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public J6 a(FunderfulQRScanActivity funderfulQRScanActivity) {
            g.b(funderfulQRScanActivity);
            return new C2300v0(this.a, new C1661c2(), funderfulQRScanActivity);
        }

        private C2296u0(C2186a c2186a) {
            this.a = c2186a;
        }
    }

    /* JADX INFO: renamed from: y7.c$u1, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class C2297u1 implements InterfaceC1744l4 {
        private final C2186a a;
        private final C2273o1 b;
        private final C2297u1 c;

        private OnlineCheckInNoticeFragment c(OnlineCheckInNoticeFragment onlineCheckInNoticeFragment) {
            p012e7.c.a(onlineCheckInNoticeFragment, this.b.f());
            L9.g.a(onlineCheckInNoticeFragment, (d) this.a.V.get());
            L9.g.c(onlineCheckInNoticeFragment, (OnlineCheckInScreenStore) this.b.q.get());
            L9.g.b(onlineCheckInNoticeFragment, (x8.X2) this.a.p2.get());
            return onlineCheckInNoticeFragment;
        }

        @Override // dagger.android.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(OnlineCheckInNoticeFragment onlineCheckInNoticeFragment) {
            c(onlineCheckInNoticeFragment);
        }

        private C2297u1(C2186a c2186a, C2273o1 c2273o1, OnlineCheckInNoticeFragment onlineCheckInNoticeFragment) {
            this.c = this;
            this.a = c2186a;
            this.b = c2273o1;
        }
    }

    /* JADX INFO: renamed from: y7.c$u2, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class C2298u2 implements InterfaceC1772o5 {
        private final C2186a a;
        private final Y1 b;
        private final C2298u2 c;

        /* JADX WARN: Multi-variable type inference failed */
        private PremierAccessTicketSelectFragment c(PremierAccessTicketSelectFragment premierAccessTicketSelectFragment) {
            p012e7.c.a(premierAccessTicketSelectFragment, this.b.n());
            P8.u.b(premierAccessTicketSelectFragment, (TicketSelectScreenStore) this.b.w.get());
            P8.u.a(premierAccessTicketSelectFragment, (y8.b) this.b.x.get());
            ia.F1.a(premierAccessTicketSelectFragment, (d) this.b.c.get());
            ia.F1.c(premierAccessTicketSelectFragment, (x8.o3) this.b.r.get());
            ia.F1.b(premierAccessTicketSelectFragment, (p069w7.U) this.a.k1.get());
            return premierAccessTicketSelectFragment;
        }

        @Override // dagger.android.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(PremierAccessTicketSelectFragment premierAccessTicketSelectFragment) {
            c(premierAccessTicketSelectFragment);
        }

        private C2298u2(C2186a c2186a, Y1 y1, PremierAccessTicketSelectFragment premierAccessTicketSelectFragment) {
            this.c = this;
            this.a = c2186a;
            this.b = y1;
        }
    }

    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class u3 implements InterfaceC1711h7.a {
        private final C2186a a;

        @Override // dagger.android.a.InterfaceC0080a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public InterfaceC1711h7 a(TicketDetailActivity ticketDetailActivity) {
            g.b(ticketDetailActivity);
            return new v3(this.a, new C1818t7(), ticketDetailActivity);
        }

        private u3(C2186a c2186a) {
            this.a = c2186a;
        }
    }

    /* JADX INFO: renamed from: y7.c$v, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class C2299v implements InterfaceC1699g4 {
        private final C2186a a;
        private final C2273o1 b;
        private final C2299v c;

        /* JADX WARN: Multi-variable type inference failed */
        private CheckInFragment c(CheckInFragment checkInFragment) {
            p012e7.c.a(checkInFragment, this.b.f());
            z.b(checkInFragment, (p069w7.U) this.a.k1.get());
            z.a(checkInFragment, (d) this.a.V.get());
            z.d(checkInFragment, (OnlineCheckInScreenStore) this.b.q.get());
            z.c(checkInFragment, (x8.X2) this.a.p2.get());
            return checkInFragment;
        }

        @Override // dagger.android.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(CheckInFragment checkInFragment) {
            c(checkInFragment);
        }

        private C2299v(C2186a c2186a, C2273o1 c2273o1, CheckInFragment checkInFragment) {
            this.c = this;
            this.a = c2186a;
            this.b = c2273o1;
        }
    }

    /* JADX INFO: renamed from: y7.c$v0, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class C2300v0 implements J6 {
        private final C2186a a;
        private final C2300v0 b;
        private h<androidx.lifecycle.I> c;
        private h<x8.E0> d;
        private h<FunderfulQRScanActivity> e;
        private h f;
        private h<androidx.lifecycle.K.b> g;
        private h<FunderfulQRScanScreenStore> h;

        private void b(C1661c2 c1661c2, FunderfulQRScanActivity funderfulQRScanActivity) {
            this.c = p015f7.c.c(C1679e2.a(c1661c2, this.a.V));
            this.d = p015f7.c.c(x8.F0.a(this.a.z1));
            this.e = e.a(funderfulQRScanActivity);
            f fVarB = f.b(2).c(BaseScreenStore.class, this.a.W).c(FunderfulQRScanScreenStore.class, this.c).b();
            this.f = fVarB;
            jp.tokyodisneyresort.portalapp.di.modules.B0 b0A = jp.tokyodisneyresort.portalapp.di.modules.B0.a(fVarB);
            this.g = b0A;
            this.h = p015f7.c.c(C1670d2.a(c1661c2, this.e, b0A));
        }

        /* JADX WARN: Multi-variable type inference failed */
        private FunderfulQRScanActivity d(FunderfulQRScanActivity funderfulQRScanActivity) {
            r0.m(funderfulQRScanActivity, f());
            r0.f(funderfulQRScanActivity, this.a.u1());
            r0.a(funderfulQRScanActivity, (d) this.a.V.get());
            r0.k(funderfulQRScanActivity, (NewsStoreWrapper) this.a.N0.get());
            r0.i(funderfulQRScanActivity, (x8.R2) this.a.Q0.get());
            r0.j(funderfulQRScanActivity, (q) this.a.R0.get());
            r0.d(funderfulQRScanActivity, (BaseFastPassStoreWrapper) this.a.S0.get());
            r0.b(funderfulQRScanActivity, (x8.d) this.a.e1.get());
            r0.c(funderfulQRScanActivity, (q) this.a.f1.get());
            r0.e(funderfulQRScanActivity, this.a.u1());
            r0.h(funderfulQRScanActivity, (LocationStoreWrapper) this.a.g1.get());
            r0.l(funderfulQRScanActivity, (UserStoreWrapper) this.a.h1.get());
            r0.g(funderfulQRScanActivity, (p069w7.U) this.a.k1.get());
            i9.q.b(funderfulQRScanActivity, this.a.v1());
            i9.q.c(funderfulQRScanActivity, (d) this.a.V.get());
            i9.q.a(funderfulQRScanActivity, this.d.get());
            i9.q.d(funderfulQRScanActivity, this.h.get());
            return funderfulQRScanActivity;
        }

        private Map<Class<? extends androidx.lifecycle.I>, b<androidx.lifecycle.I>> e() {
            return AbstractC1926u.n(BaseScreenStore.class, this.a.W, FunderfulQRScanScreenStore.class, this.c);
        }

        private androidx.lifecycle.K.b f() {
            return jp.tokyodisneyresort.portalapp.di.modules.B0.c(e());
        }

        @Override // dagger.android.a
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void a(FunderfulQRScanActivity funderfulQRScanActivity) {
            d(funderfulQRScanActivity);
        }

        private C2300v0(C2186a c2186a, C1661c2 c1661c2, FunderfulQRScanActivity funderfulQRScanActivity) {
            this.b = this;
            this.a = c2186a;
            b(c1661c2, funderfulQRScanActivity);
        }
    }

    /* JADX INFO: renamed from: y7.c$v1, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class C2301v1 implements O4.a {
        private final C2186a a;
        private final J1 b;

        @Override // dagger.android.a.InterfaceC0080a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public O4 a(OrderCompleteFragment orderCompleteFragment) {
            g.b(orderCompleteFragment);
            return new C2305w1(this.a, this.b, orderCompleteFragment);
        }

        private C2301v1(C2186a c2186a, J1 j1) {
            this.a = c2186a;
            this.b = j1;
        }
    }

    /* JADX INFO: renamed from: y7.c$v2, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class C2302v2 implements InterfaceC1781p5.a {
        private final C2186a a;
        private final Y1 b;

        @Override // dagger.android.a.InterfaceC0080a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public InterfaceC1781p5 a(PremierAccessTimeSelectFragment premierAccessTimeSelectFragment) {
            g.b(premierAccessTimeSelectFragment);
            return new C2306w2(this.a, this.b, new C1870z5(), premierAccessTimeSelectFragment);
        }

        private C2302v2(C2186a c2186a, Y1 y1) {
            this.a = c2186a;
            this.b = y1;
        }
    }

    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class v3 implements InterfaceC1711h7 {
        private final C2186a a;
        private final v3 b;
        private h<androidx.lifecycle.I> c;
        private h<TicketDetailActivity> d;
        private h e;
        private h<androidx.lifecycle.K.b> f;
        private h<TicketDetailScreenStore> g;
        private h<x8.D3> h;

        private void b(C1818t7 c1818t7, TicketDetailActivity ticketDetailActivity) {
            this.c = p015f7.c.c(C1845w7.a(c1818t7, this.a.V));
            this.d = e.a(ticketDetailActivity);
            f fVarB = f.b(2).c(BaseScreenStore.class, this.a.W).c(TicketDetailScreenStore.class, this.c).b();
            this.e = fVarB;
            jp.tokyodisneyresort.portalapp.di.modules.B0 b0A = jp.tokyodisneyresort.portalapp.di.modules.B0.a(fVarB);
            this.f = b0A;
            this.g = p015f7.c.c(C1827u7.a(c1818t7, this.d, b0A));
            this.h = p015f7.c.c(C1836v7.a(c1818t7, this.a.z1, this.a.Z0));
        }

        /* JADX WARN: Multi-variable type inference failed */
        private TicketDetailActivity d(TicketDetailActivity ticketDetailActivity) {
            r0.m(ticketDetailActivity, f());
            r0.f(ticketDetailActivity, this.a.u1());
            r0.a(ticketDetailActivity, (d) this.a.V.get());
            r0.k(ticketDetailActivity, (NewsStoreWrapper) this.a.N0.get());
            r0.i(ticketDetailActivity, (x8.R2) this.a.Q0.get());
            r0.j(ticketDetailActivity, (q) this.a.R0.get());
            r0.d(ticketDetailActivity, (BaseFastPassStoreWrapper) this.a.S0.get());
            r0.b(ticketDetailActivity, (x8.d) this.a.e1.get());
            r0.c(ticketDetailActivity, (q) this.a.f1.get());
            r0.e(ticketDetailActivity, this.a.u1());
            r0.h(ticketDetailActivity, (LocationStoreWrapper) this.a.g1.get());
            r0.l(ticketDetailActivity, (UserStoreWrapper) this.a.h1.get());
            r0.g(ticketDetailActivity, (p069w7.U) this.a.k1.get());
            ra.y.b(ticketDetailActivity, (d) this.a.V.get());
            ra.y.c(ticketDetailActivity, this.g.get());
            ra.y.a(ticketDetailActivity, this.h.get());
            return ticketDetailActivity;
        }

        private Map<Class<? extends androidx.lifecycle.I>, b<androidx.lifecycle.I>> e() {
            return AbstractC1926u.n(BaseScreenStore.class, this.a.W, TicketDetailScreenStore.class, this.c);
        }

        private androidx.lifecycle.K.b f() {
            return jp.tokyodisneyresort.portalapp.di.modules.B0.c(e());
        }

        @Override // dagger.android.a
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void a(TicketDetailActivity ticketDetailActivity) {
            d(ticketDetailActivity);
        }

        private v3(C2186a c2186a, C1818t7 c1818t7, TicketDetailActivity ticketDetailActivity) {
            this.b = this;
            this.a = c2186a;
            b(c1818t7, ticketDetailActivity);
        }
    }

    /* JADX INFO: renamed from: y7.c$w, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class C2303w implements L4.a {
        private final C2186a a;
        private final J1 b;

        @Override // dagger.android.a.InterfaceC0080a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public L4 a(ConvenienceStoreFragment convenienceStoreFragment) {
            g.b(convenienceStoreFragment);
            return new C2307x(this.a, this.b, convenienceStoreFragment);
        }

        private C2303w(C2186a c2186a, J1 j1) {
            this.a = c2186a;
            this.b = j1;
        }
    }

    /* JADX INFO: renamed from: y7.c$w0, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class C2304w0 implements K6.a {
        private final C2186a a;

        @Override // dagger.android.a.InterfaceC0080a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public K6 a(FutureMultiAssignActivity futureMultiAssignActivity) {
            g.b(futureMultiAssignActivity);
            return new C2308x0(this.a, new C1688f2(), futureMultiAssignActivity);
        }

        private C2304w0(C2186a c2186a) {
            this.a = c2186a;
        }
    }

    /* JADX INFO: renamed from: y7.c$w1, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class C2305w1 implements O4 {
        private final C2186a a;
        private final J1 b;
        private final C2305w1 c;

        /* JADX WARN: Multi-variable type inference failed */
        private OrderCompleteFragment c(OrderCompleteFragment orderCompleteFragment) {
            p012e7.c.a(orderCompleteFragment, this.b.g());
            S9.h.a(orderCompleteFragment, (d) this.a.V.get());
            S9.h.d(orderCompleteFragment, (PhotoScreenStore) this.b.t.get());
            S9.h.c(orderCompleteFragment, (h3) this.b.u.get());
            S9.h.b(orderCompleteFragment, (p069w7.U) this.a.k1.get());
            return orderCompleteFragment;
        }

        @Override // dagger.android.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(OrderCompleteFragment orderCompleteFragment) {
            c(orderCompleteFragment);
        }

        private C2305w1(C2186a c2186a, J1 j1, OrderCompleteFragment orderCompleteFragment) {
            this.c = this;
            this.a = c2186a;
            this.b = j1;
        }
    }

    /* JADX INFO: renamed from: y7.c$w2, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class C2306w2 implements InterfaceC1781p5 {
        private final C2186a a;
        private final Y1 b;
        private final C2306w2 c;
        private h<Q8.A> d;
        private h<PremierAccessTimeSelectFragment> e;
        private h<E8.b> f;
        private h<ContentTimeSelectScreenStore> g;

        private void b(C1870z5 c1870z5, PremierAccessTimeSelectFragment premierAccessTimeSelectFragment) {
            this.d = p015f7.c.c(Q8.B.a());
            this.e = e.a(premierAccessTimeSelectFragment);
            h<E8.b> hVarC = p015f7.c.c(A5.a(c1870z5, this.b.c));
            this.f = hVarC;
            this.g = p015f7.c.c(B5.a(c1870z5, this.e, hVarC));
        }

        /* JADX WARN: Multi-variable type inference failed */
        private PremierAccessTimeSelectFragment d(PremierAccessTimeSelectFragment premierAccessTimeSelectFragment) {
            p012e7.c.a(premierAccessTimeSelectFragment, this.b.n());
            Q8.t.a(premierAccessTimeSelectFragment, (z8.b) this.b.A.get());
            Q8.t.b(premierAccessTimeSelectFragment, (ContentTimeSelectScreenShareStore) this.b.B.get());
            Q8.t.d(premierAccessTimeSelectFragment, this.d.get());
            Q8.t.c(premierAccessTimeSelectFragment, this.g.get());
            ia.M1.b(premierAccessTimeSelectFragment, (PremierAccessScreenStore) this.b.v.get());
            ia.M1.a(premierAccessTimeSelectFragment, (x8.o3) this.b.r.get());
            ia.M1.c(premierAccessTimeSelectFragment, (d) this.b.c.get());
            ia.M1.d(premierAccessTimeSelectFragment, (p069w7.U) this.a.k1.get());
            return premierAccessTimeSelectFragment;
        }

        @Override // dagger.android.a
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void a(PremierAccessTimeSelectFragment premierAccessTimeSelectFragment) {
            d(premierAccessTimeSelectFragment);
        }

        private C2306w2(C2186a c2186a, Y1 y1, C1870z5 c1870z5, PremierAccessTimeSelectFragment premierAccessTimeSelectFragment) {
            this.c = this;
            this.a = c2186a;
            this.b = y1;
            b(c1870z5, premierAccessTimeSelectFragment);
        }
    }

    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class w3 implements InterfaceC1720i7.a {
        private final C2186a a;

        @Override // dagger.android.a.InterfaceC0080a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public InterfaceC1720i7 a(TicketQRScanActivity ticketQRScanActivity) {
            g.b(ticketQRScanActivity);
            return new x3(this.a, new C1854x7(), ticketQRScanActivity);
        }

        private w3(C2186a c2186a) {
            this.a = c2186a;
        }
    }

    /* JADX INFO: renamed from: y7.c$x, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class C2307x implements L4 {
        private final C2186a a;
        private final J1 b;
        private final C2307x c;

        /* JADX WARN: Multi-variable type inference failed */
        private ConvenienceStoreFragment c(ConvenienceStoreFragment convenienceStoreFragment) {
            p012e7.c.a(convenienceStoreFragment, this.b.g());
            aa.e.a(convenienceStoreFragment, (d) this.a.V.get());
            aa.e.d(convenienceStoreFragment, (PhotoScreenStore) this.b.t.get());
            aa.e.c(convenienceStoreFragment, (h3) this.b.u.get());
            aa.e.b(convenienceStoreFragment, (p069w7.U) this.a.k1.get());
            return convenienceStoreFragment;
        }

        @Override // dagger.android.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(ConvenienceStoreFragment convenienceStoreFragment) {
            c(convenienceStoreFragment);
        }

        private C2307x(C2186a c2186a, J1 j1, ConvenienceStoreFragment convenienceStoreFragment) {
            this.c = this;
            this.a = c2186a;
            this.b = j1;
        }
    }

    /* JADX INFO: renamed from: y7.c$x0, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class C2308x0 implements K6 {
        private final C2186a a;
        private final C2308x0 b;
        private h<androidx.lifecycle.I> c;
        private h<x8.G0> d;
        private h<FutureMultiAssignActivity> e;
        private h f;
        private h<androidx.lifecycle.K.b> g;
        private h<FutureMultiAssignScreenStore> h;

        private void b(C1688f2 c1688f2, FutureMultiAssignActivity futureMultiAssignActivity) {
            this.c = p015f7.c.c(C1715i2.a(c1688f2, this.a.V));
            this.d = p015f7.c.c(C1697g2.a(c1688f2, this.a.r2));
            this.e = e.a(futureMultiAssignActivity);
            f fVarB = f.b(2).c(BaseScreenStore.class, this.a.W).c(FutureMultiAssignScreenStore.class, this.c).b();
            this.f = fVarB;
            jp.tokyodisneyresort.portalapp.di.modules.B0 b0A = jp.tokyodisneyresort.portalapp.di.modules.B0.a(fVarB);
            this.g = b0A;
            this.h = p015f7.c.c(C1706h2.a(c1688f2, this.e, b0A));
        }

        /* JADX WARN: Multi-variable type inference failed */
        private FutureMultiAssignActivity d(FutureMultiAssignActivity futureMultiAssignActivity) {
            r0.m(futureMultiAssignActivity, f());
            r0.f(futureMultiAssignActivity, this.a.u1());
            r0.a(futureMultiAssignActivity, (d) this.a.V.get());
            r0.k(futureMultiAssignActivity, (NewsStoreWrapper) this.a.N0.get());
            r0.i(futureMultiAssignActivity, (x8.R2) this.a.Q0.get());
            r0.j(futureMultiAssignActivity, (q) this.a.R0.get());
            r0.d(futureMultiAssignActivity, (BaseFastPassStoreWrapper) this.a.S0.get());
            r0.b(futureMultiAssignActivity, (x8.d) this.a.e1.get());
            r0.c(futureMultiAssignActivity, (q) this.a.f1.get());
            r0.e(futureMultiAssignActivity, this.a.u1());
            r0.h(futureMultiAssignActivity, (LocationStoreWrapper) this.a.g1.get());
            r0.l(futureMultiAssignActivity, (UserStoreWrapper) this.a.h1.get());
            r0.g(futureMultiAssignActivity, (p069w7.U) this.a.k1.get());
            j9.j.a(futureMultiAssignActivity, this.d.get());
            j9.j.c(futureMultiAssignActivity, this.h.get());
            j9.j.b(futureMultiAssignActivity, (d) this.a.V.get());
            return futureMultiAssignActivity;
        }

        private Map<Class<? extends androidx.lifecycle.I>, b<androidx.lifecycle.I>> e() {
            return AbstractC1926u.n(BaseScreenStore.class, this.a.W, FutureMultiAssignScreenStore.class, this.c);
        }

        private androidx.lifecycle.K.b f() {
            return jp.tokyodisneyresort.portalapp.di.modules.B0.c(e());
        }

        @Override // dagger.android.a
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void a(FutureMultiAssignActivity futureMultiAssignActivity) {
            d(futureMultiAssignActivity);
        }

        private C2308x0(C2186a c2186a, C1688f2 c1688f2, FutureMultiAssignActivity futureMultiAssignActivity) {
            this.b = this;
            this.a = c2186a;
            b(c1688f2, futureMultiAssignActivity);
        }
    }

    /* JADX INFO: renamed from: y7.c$x1, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class C2309x1 implements P4.a {
        private final C2186a a;
        private final J1 b;

        @Override // dagger.android.a.InterfaceC0080a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public P4 a(OrderConfirmationFragment orderConfirmationFragment) {
            g.b(orderConfirmationFragment);
            return new C2313y1(this.a, this.b, orderConfirmationFragment);
        }

        private C2309x1(C2186a c2186a, J1 j1) {
            this.a = c2186a;
            this.b = j1;
        }
    }

    /* JADX INFO: renamed from: y7.c$x2, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class C2310x2 implements InterfaceC1666c7.a {
        private final C2186a a;

        @Override // dagger.android.a.InterfaceC0080a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public InterfaceC1666c7 a(PriorityPassActivity priorityPassActivity) {
            g.b(priorityPassActivity);
            return new C2314y2(this.a, new C5(), priorityPassActivity);
        }

        private C2310x2(C2186a c2186a) {
            this.a = c2186a;
        }
    }

    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class x3 implements InterfaceC1720i7 {
        private final C2186a a;
        private final x3 b;
        private h<androidx.lifecycle.I> c;
        private h<x8.G3> d;
        private h<TicketQRScanActivity> e;
        private h f;
        private h<androidx.lifecycle.K.b> g;
        private h<TicketQRScanScreenStore> h;

        private void b(C1854x7 c1854x7, TicketQRScanActivity ticketQRScanActivity) {
            this.c = p015f7.c.c(A7.a(c1854x7, this.a.V));
            this.d = p015f7.c.c(C1863y7.a(c1854x7, this.a.z1, this.a.Z0, this.a.d1, this.a.n2));
            this.e = e.a(ticketQRScanActivity);
            f fVarB = f.b(2).c(BaseScreenStore.class, this.a.W).c(TicketQRScanScreenStore.class, this.c).b();
            this.f = fVarB;
            jp.tokyodisneyresort.portalapp.di.modules.B0 b0A = jp.tokyodisneyresort.portalapp.di.modules.B0.a(fVarB);
            this.g = b0A;
            this.h = p015f7.c.c(z7.a(c1854x7, this.e, b0A));
        }

        /* JADX WARN: Multi-variable type inference failed */
        private TicketQRScanActivity d(TicketQRScanActivity ticketQRScanActivity) {
            r0.m(ticketQRScanActivity, f());
            r0.f(ticketQRScanActivity, this.a.u1());
            r0.a(ticketQRScanActivity, (d) this.a.V.get());
            r0.k(ticketQRScanActivity, (NewsStoreWrapper) this.a.N0.get());
            r0.i(ticketQRScanActivity, (x8.R2) this.a.Q0.get());
            r0.j(ticketQRScanActivity, (q) this.a.R0.get());
            r0.d(ticketQRScanActivity, (BaseFastPassStoreWrapper) this.a.S0.get());
            r0.b(ticketQRScanActivity, (x8.d) this.a.e1.get());
            r0.c(ticketQRScanActivity, (q) this.a.f1.get());
            r0.e(ticketQRScanActivity, this.a.u1());
            r0.h(ticketQRScanActivity, (LocationStoreWrapper) this.a.g1.get());
            r0.l(ticketQRScanActivity, (UserStoreWrapper) this.a.h1.get());
            r0.g(ticketQRScanActivity, (p069w7.U) this.a.k1.get());
            la.J.a(ticketQRScanActivity, this.d.get());
            la.J.c(ticketQRScanActivity, this.h.get());
            la.J.b(ticketQRScanActivity, (d) this.a.V.get());
            la.J.d(ticketQRScanActivity, (o4) this.a.P1.get());
            la.J.e(ticketQRScanActivity, (q) this.a.Q1.get());
            return ticketQRScanActivity;
        }

        private Map<Class<? extends androidx.lifecycle.I>, b<androidx.lifecycle.I>> e() {
            return AbstractC1926u.n(BaseScreenStore.class, this.a.W, TicketQRScanScreenStore.class, this.c);
        }

        private androidx.lifecycle.K.b f() {
            return jp.tokyodisneyresort.portalapp.di.modules.B0.c(e());
        }

        @Override // dagger.android.a
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void a(TicketQRScanActivity ticketQRScanActivity) {
            d(ticketQRScanActivity);
        }

        private x3(C2186a c2186a, C1854x7 c1854x7, TicketQRScanActivity ticketQRScanActivity) {
            this.b = this;
            this.a = c2186a;
            b(c1854x7, ticketQRScanActivity);
        }
    }

    /* JADX INFO: renamed from: y7.c$y, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class C2311y implements b {
        private final C2186a a;
        private final C2311y b;
        private h<CreditInfoScreenStoreWrapper> c;
        private h<x8.w> d;
        private h<q<D8.c>> e;

        private void b(jp.tokyodisneyresort.portalapp.di.modules.K0 k0) {
            this.c = p015f7.c.c(jp.tokyodisneyresort.portalapp.di.modules.N0.a(k0));
            this.d = p015f7.c.c(jp.tokyodisneyresort.portalapp.di.modules.M0.a(k0, this.a.f2));
            this.e = p015f7.c.c(jp.tokyodisneyresort.portalapp.di.modules.L0.a(k0, this.c));
        }

        /* JADX WARN: Multi-variable type inference failed */
        private CreditInfoActivity c(CreditInfoActivity creditInfoActivity) {
            r0.m(creditInfoActivity, this.a.L1());
            r0.f(creditInfoActivity, this.a.u1());
            r0.a(creditInfoActivity, (d) this.a.V.get());
            r0.k(creditInfoActivity, (NewsStoreWrapper) this.a.N0.get());
            r0.i(creditInfoActivity, (x8.R2) this.a.Q0.get());
            r0.j(creditInfoActivity, (q) this.a.R0.get());
            r0.d(creditInfoActivity, (BaseFastPassStoreWrapper) this.a.S0.get());
            r0.b(creditInfoActivity, (x8.d) this.a.e1.get());
            r0.c(creditInfoActivity, (q) this.a.f1.get());
            r0.e(creditInfoActivity, this.a.u1());
            r0.h(creditInfoActivity, (LocationStoreWrapper) this.a.g1.get());
            r0.l(creditInfoActivity, (UserStoreWrapper) this.a.h1.get());
            r0.g(creditInfoActivity, (p069w7.U) this.a.k1.get());
            R8.y.c(creditInfoActivity, this.c.get());
            R8.y.a(creditInfoActivity, this.d.get());
            R8.y.b(creditInfoActivity, this.e.get());
            return creditInfoActivity;
        }

        @Override // p077y7.b
        public void a(CreditInfoActivity creditInfoActivity) {
            c(creditInfoActivity);
        }

        private C2311y(C2186a c2186a, jp.tokyodisneyresort.portalapp.di.modules.K0 k0) {
            this.b = this;
            this.a = c2186a;
            b(k0);
        }
    }

    /* JADX INFO: renamed from: y7.c$y0, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class C2312y0 implements L6.a {
        private final C2186a a;

        @Override // dagger.android.a.InterfaceC0080a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public L6 a(GoodsBarcodeScanActivity goodsBarcodeScanActivity) {
            g.b(goodsBarcodeScanActivity);
            return new C2316z0(this.a, new C1751m2(), goodsBarcodeScanActivity);
        }

        private C2312y0(C2186a c2186a) {
            this.a = c2186a;
        }
    }

    /* JADX INFO: renamed from: y7.c$y1, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class C2313y1 implements P4 {
        private final C2186a a;
        private final J1 b;
        private final C2313y1 c;

        /* JADX WARN: Multi-variable type inference failed */
        private OrderConfirmationFragment c(OrderConfirmationFragment orderConfirmationFragment) {
            p012e7.c.a(orderConfirmationFragment, this.b.g());
            Y9.K.a(orderConfirmationFragment, (d) this.a.V.get());
            Y9.K.d(orderConfirmationFragment, (PhotoScreenStore) this.b.t.get());
            Y9.K.c(orderConfirmationFragment, (h3) this.b.u.get());
            Y9.K.b(orderConfirmationFragment, (p069w7.U) this.a.k1.get());
            return orderConfirmationFragment;
        }

        @Override // dagger.android.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(OrderConfirmationFragment orderConfirmationFragment) {
            c(orderConfirmationFragment);
        }

        private C2313y1(C2186a c2186a, J1 j1, OrderConfirmationFragment orderConfirmationFragment) {
            this.c = this;
            this.a = c2186a;
            this.b = j1;
        }
    }

    /* JADX INFO: renamed from: y7.c$y2, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class C2314y2 implements InterfaceC1666c7 {
        private final C2186a a;
        private final C2314y2 b;
        private h<androidx.lifecycle.I> c;
        private h<H5.a> d;
        private h<G5.a> e;
        private h<F5.a> f;
        private h<E5.a> g;
        private h<D5.a> h;
        private h<PriorityPassActivity> i;
        private h j;
        private h<androidx.lifecycle.K.b> k;
        private h<PriorityPassScreenStore> l;
        private h<c8.e> m;
        private h<x8.q3> n;
        private h<TicketSelectScreenStore> o;
        private h<y8.b> p;
        private h<FacilitySelectScreenStore> q;
        private h<FacilityDetailScreenStore> r;

        /* JADX INFO: renamed from: y7.c$y2$a */
        /* JADX INFO: compiled from: DaggerApplicationComponent.java */
        class a implements h<H5.a> {
            a() {
            }

            @Override // p042o7.b
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public H5.a get() {
                return new H2(C2314y2.this.a, C2314y2.this.b);
            }
        }

        /* JADX INFO: renamed from: y7.c$y2$b */
        /* JADX INFO: compiled from: DaggerApplicationComponent.java */
        class b implements h<G5.a> {
            b() {
            }

            @Override // p042o7.b
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public G5.a get() {
                return new F2(C2314y2.this.a, C2314y2.this.b);
            }
        }

        /* JADX INFO: renamed from: y7.c$y2$c, reason: collision with other inner class name */
        /* JADX INFO: compiled from: DaggerApplicationComponent.java */
        class C0136c implements h<F5.a> {
            C0136c() {
            }

            @Override // p042o7.b
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public F5.a get() {
                return new D2(C2314y2.this.a, C2314y2.this.b);
            }
        }

        /* JADX INFO: renamed from: y7.c$y2$d */
        /* JADX INFO: compiled from: DaggerApplicationComponent.java */
        class d implements h<E5.a> {
            d() {
            }

            @Override // p042o7.b
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public E5.a get() {
                return new B2(C2314y2.this.a, C2314y2.this.b);
            }
        }

        /* JADX INFO: renamed from: y7.c$y2$e */
        /* JADX INFO: compiled from: DaggerApplicationComponent.java */
        class e implements h<D5.a> {
            e() {
            }

            @Override // p042o7.b
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public D5.a get() {
                return new C2318z2(C2314y2.this.a, C2314y2.this.b);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public DispatchingAndroidInjector<Object> k() {
            return dagger.android.b.a(o(), AbstractC1926u.l());
        }

        private void l(C5 c9, PriorityPassActivity priorityPassActivity) {
            this.c = p015f7.c.c(M5.a(c9, this.a.V));
            this.d = new a();
            this.e = new b();
            this.f = new C0136c();
            this.g = new d();
            this.h = new e();
            this.i = p015f7.e.a(priorityPassActivity);
            f fVarB = f.b(2).c(BaseScreenStore.class, this.a.W).c(PriorityPassScreenStore.class, this.c).b();
            this.j = fVarB;
            jp.tokyodisneyresort.portalapp.di.modules.B0 b0A = jp.tokyodisneyresort.portalapp.di.modules.B0.a(fVarB);
            this.k = b0A;
            this.l = p015f7.c.c(L5.a(c9, this.i, b0A));
            this.m = c8.f.a(this.a.D1, this.a.z1, this.a.Z0, this.a.I0, this.a.d1, this.a.D0);
            this.n = p015f7.c.c(K5.a(c9, this.a.Z0, this.a.z1, this.a.d1, this.a.I0, this.a.L1, this.a.n2, this.a.D0, this.m));
            this.o = p015f7.c.c(O5.a(c9, this.l));
            this.p = p015f7.c.c(N5.a(c9, this.n));
            this.q = p015f7.c.c(J5.a(c9, this.l));
            this.r = p015f7.c.c(I5.a(c9, this.l));
        }

        /* JADX WARN: Multi-variable type inference failed */
        private PriorityPassActivity n(PriorityPassActivity priorityPassActivity) {
            r0.m(priorityPassActivity, q());
            r0.f(priorityPassActivity, this.a.u1());
            r0.a(priorityPassActivity, (w8.d) this.a.V.get());
            r0.k(priorityPassActivity, (NewsStoreWrapper) this.a.N0.get());
            r0.i(priorityPassActivity, (x8.R2) this.a.Q0.get());
            r0.j(priorityPassActivity, (q) this.a.R0.get());
            r0.d(priorityPassActivity, (BaseFastPassStoreWrapper) this.a.S0.get());
            r0.b(priorityPassActivity, (x8.d) this.a.e1.get());
            r0.c(priorityPassActivity, (q) this.a.f1.get());
            r0.e(priorityPassActivity, this.a.u1());
            r0.h(priorityPassActivity, (LocationStoreWrapper) this.a.g1.get());
            r0.l(priorityPassActivity, (UserStoreWrapper) this.a.h1.get());
            r0.g(priorityPassActivity, (p069w7.U) this.a.k1.get());
            ja.j.b(priorityPassActivity, k());
            ja.j.c(priorityPassActivity, (w8.d) this.a.V.get());
            ja.j.d(priorityPassActivity, this.l.get());
            ja.j.a(priorityPassActivity, this.n.get());
            return priorityPassActivity;
        }

        private Map<Class<?>, p042o7.b<dagger.android.a.InterfaceC0080a<?>>> o() {
            return AbstractC1926u.b(50).f(DebugSettingsActivity.class, this.a.c).f(MainActivity.class, this.a.d).f(LoginActivity.class, this.a.e).f(LoginOneIDActivity.class, this.a.f).f(AvatarSelectActivity.class, this.a.g).f(TicketDetailActivity.class, this.a.h).f(ParkInformationActivity.class, this.a.i).f(NewsListActivity.class, this.a.j).f(PhotoKeyActivity.class, this.a.k).f(PhotoActivity.class, this.a.l).f(PhotoMapActivity.class, this.a.m).f(TicketQRScanActivity.class, this.a.n).f(EntryRequestActivity.class, this.a.o).f(EntryRequestInfoActivity.class, this.a.p).f(RefactoredFastPassActivity.class, this.a.q).f(PriorityPassActivity.class, this.a.r).f(OnlineCheckInActivity.class, this.a.s).f(PushLoadingActivity.class, this.a.t).f(DetailActivity.class, this.a.u).f(DetailMapActivity.class, this.a.v).f(FacilityDetailActivity.class, this.a.w).f(ExperienceShareActivity.class, this.a.x).f(FutureMultiAssignActivity.class, this.a.y).f(TpsTicketSelectActivity.class, this.a.z).f(NicknameChangeActivity.class, this.a.A).f(NewsDetailActivity.class, this.a.B).f(TpsWebViewActivity.class, this.a.C).f(Tvc2WebViewActivity.class, this.a.D).f(UserSettingsActivity.class, this.a.E).f(M8.b.class, this.a.F).f(PurchaseHistoryActivity.class, this.a.G).f(PremierAccessActivity.class, this.a.H).f(RecommendFoodsDetailActivity.class, this.a.I).f(MobileOrderWebViewActivity.class, this.a.J).f(MobileOrderConflictActivity.class, this.a.K).f(MobileOrderTicketSelectActivity.class, this.a.L).f(MessageDetailActivity.class, this.a.M).f(MessageListActivity.class, this.a.N).f(FunderfulQRScanActivity.class, this.a.O).f(SpotLightDetailActivity.class, this.a.P).f(UseDateSelectActivity.class, this.a.Q).f(NotificationSettingsActivity.class, this.a.R).f(BrazeRoutingActivity.class, this.a.S).f(GoodsBarcodeScanActivity.class, this.a.T).f(JoinGroupIdActivity.class, this.a.U).f(PriorityPassTicketSelectFragment.class, this.d).f(PriorityPassFacilitySelectFragment.class, this.e).f(PriorityPassFacilityDetailFragment.class, this.f).f(PriorityPassConflictFragment.class, this.g).f(PriorityPassConfirmFragment.class, this.h).a();
        }

        private Map<Class<? extends androidx.lifecycle.I>, p042o7.b<androidx.lifecycle.I>> p() {
            return AbstractC1926u.n(BaseScreenStore.class, this.a.W, PriorityPassScreenStore.class, this.c);
        }

        private androidx.lifecycle.K.b q() {
            return jp.tokyodisneyresort.portalapp.di.modules.B0.c(p());
        }

        @Override // dagger.android.a
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public void a(PriorityPassActivity priorityPassActivity) {
            n(priorityPassActivity);
        }

        private C2314y2(C2186a c2186a, C5 c9, PriorityPassActivity priorityPassActivity) {
            this.b = this;
            this.a = c2186a;
            l(c9, priorityPassActivity);
        }
    }

    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class y3 implements InterfaceC1729j7.a {
        private final C2186a a;

        @Override // dagger.android.a.InterfaceC0080a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public InterfaceC1729j7 a(TpsTicketSelectActivity tpsTicketSelectActivity) {
            g.b(tpsTicketSelectActivity);
            return new z3(this.a, new B7(), tpsTicketSelectActivity);
        }

        private y3(C2186a c2186a) {
            this.a = c2186a;
        }
    }

    /* JADX INFO: renamed from: y7.c$z, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class C2315z implements B6.a {
        private final C2186a a;

        @Override // dagger.android.a.InterfaceC0080a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public B6 a(DebugSettingsActivity debugSettingsActivity) {
            g.b(debugSettingsActivity);
            return new A(this.a, new jp.tokyodisneyresort.portalapp.di.modules.O0(), debugSettingsActivity);
        }

        private C2315z(C2186a c2186a) {
            this.a = c2186a;
        }
    }

    /* JADX INFO: renamed from: y7.c$z0, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class C2316z0 implements L6 {
        private final C2186a a;
        private final C2316z0 b;
        private h<androidx.lifecycle.I> c;
        private h<InterfaceC1760n2.a> d;
        private h<GoodsBarcodeScanActivity> e;
        private h f;
        private h<androidx.lifecycle.K.b> g;
        private h<GoodsBarcodeScanScreenStore> h;

        /* JADX INFO: renamed from: y7.c$z0$a */
        /* JADX INFO: compiled from: DaggerApplicationComponent.java */
        class a implements h<InterfaceC1760n2.a> {
            a() {
            }

            @Override // p042o7.b
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public InterfaceC1760n2.a get() {
                return new C2257l(C2316z0.this.a, C2316z0.this.b);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public DispatchingAndroidInjector<Object> e() {
            return dagger.android.b.a(i(), AbstractC1926u.l());
        }

        private void f(C1751m2 c1751m2, GoodsBarcodeScanActivity goodsBarcodeScanActivity) {
            this.c = C1778p2.a(c1751m2, this.a.V);
            this.d = new a();
            this.e = e.a(goodsBarcodeScanActivity);
            f fVarB = f.b(2).c(BaseScreenStore.class, this.a.W).c(GoodsBarcodeScanScreenStore.class, this.c).b();
            this.f = fVarB;
            jp.tokyodisneyresort.portalapp.di.modules.B0 b0A = jp.tokyodisneyresort.portalapp.di.modules.B0.a(fVarB);
            this.g = b0A;
            this.h = p015f7.c.c(C1769o2.a(c1751m2, this.e, b0A));
        }

        /* JADX WARN: Multi-variable type inference failed */
        private GoodsBarcodeScanActivity h(GoodsBarcodeScanActivity goodsBarcodeScanActivity) {
            r0.m(goodsBarcodeScanActivity, k());
            r0.f(goodsBarcodeScanActivity, this.a.u1());
            r0.a(goodsBarcodeScanActivity, (d) this.a.V.get());
            r0.k(goodsBarcodeScanActivity, (NewsStoreWrapper) this.a.N0.get());
            r0.i(goodsBarcodeScanActivity, (x8.R2) this.a.Q0.get());
            r0.j(goodsBarcodeScanActivity, (q) this.a.R0.get());
            r0.d(goodsBarcodeScanActivity, (BaseFastPassStoreWrapper) this.a.S0.get());
            r0.b(goodsBarcodeScanActivity, (x8.d) this.a.e1.get());
            r0.c(goodsBarcodeScanActivity, (q) this.a.f1.get());
            r0.e(goodsBarcodeScanActivity, this.a.u1());
            r0.h(goodsBarcodeScanActivity, (LocationStoreWrapper) this.a.g1.get());
            r0.l(goodsBarcodeScanActivity, (UserStoreWrapper) this.a.h1.get());
            r0.g(goodsBarcodeScanActivity, (p069w7.U) this.a.k1.get());
            p9.K.a(goodsBarcodeScanActivity, e());
            p9.K.b(goodsBarcodeScanActivity, this.h.get());
            return goodsBarcodeScanActivity;
        }

        private Map<Class<?>, b<dagger.android.a.InterfaceC0080a<?>>> i() {
            return AbstractC1926u.b(46).f(DebugSettingsActivity.class, this.a.c).f(MainActivity.class, this.a.d).f(LoginActivity.class, this.a.e).f(LoginOneIDActivity.class, this.a.f).f(AvatarSelectActivity.class, this.a.g).f(TicketDetailActivity.class, this.a.h).f(ParkInformationActivity.class, this.a.i).f(NewsListActivity.class, this.a.j).f(PhotoKeyActivity.class, this.a.k).f(PhotoActivity.class, this.a.l).f(PhotoMapActivity.class, this.a.m).f(TicketQRScanActivity.class, this.a.n).f(EntryRequestActivity.class, this.a.o).f(EntryRequestInfoActivity.class, this.a.p).f(RefactoredFastPassActivity.class, this.a.q).f(PriorityPassActivity.class, this.a.r).f(OnlineCheckInActivity.class, this.a.s).f(PushLoadingActivity.class, this.a.t).f(DetailActivity.class, this.a.u).f(DetailMapActivity.class, this.a.v).f(FacilityDetailActivity.class, this.a.w).f(ExperienceShareActivity.class, this.a.x).f(FutureMultiAssignActivity.class, this.a.y).f(TpsTicketSelectActivity.class, this.a.z).f(NicknameChangeActivity.class, this.a.A).f(NewsDetailActivity.class, this.a.B).f(TpsWebViewActivity.class, this.a.C).f(Tvc2WebViewActivity.class, this.a.D).f(UserSettingsActivity.class, this.a.E).f(M8.b.class, this.a.F).f(PurchaseHistoryActivity.class, this.a.G).f(PremierAccessActivity.class, this.a.H).f(RecommendFoodsDetailActivity.class, this.a.I).f(MobileOrderWebViewActivity.class, this.a.J).f(MobileOrderConflictActivity.class, this.a.K).f(MobileOrderTicketSelectActivity.class, this.a.L).f(MessageDetailActivity.class, this.a.M).f(MessageListActivity.class, this.a.N).f(FunderfulQRScanActivity.class, this.a.O).f(SpotLightDetailActivity.class, this.a.P).f(UseDateSelectActivity.class, this.a.Q).f(NotificationSettingsActivity.class, this.a.R).f(BrazeRoutingActivity.class, this.a.S).f(GoodsBarcodeScanActivity.class, this.a.T).f(JoinGroupIdActivity.class, this.a.U).f(p9.c.class, this.d).a();
        }

        private Map<Class<? extends androidx.lifecycle.I>, b<androidx.lifecycle.I>> j() {
            return AbstractC1926u.n(BaseScreenStore.class, this.a.W, GoodsBarcodeScanScreenStore.class, this.c);
        }

        private androidx.lifecycle.K.b k() {
            return jp.tokyodisneyresort.portalapp.di.modules.B0.c(j());
        }

        @Override // dagger.android.a
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public void a(GoodsBarcodeScanActivity goodsBarcodeScanActivity) {
            h(goodsBarcodeScanActivity);
        }

        private C2316z0(C2186a c2186a, C1751m2 c1751m2, GoodsBarcodeScanActivity goodsBarcodeScanActivity) {
            this.b = this;
            this.a = c2186a;
            f(c1751m2, goodsBarcodeScanActivity);
        }
    }

    /* JADX INFO: renamed from: y7.c$z1, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class C2317z1 implements Q4.a {
        private final C2186a a;
        private final J1 b;

        @Override // dagger.android.a.InterfaceC0080a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Q4 a(OrderDetailFragment orderDetailFragment) {
            g.b(orderDetailFragment);
            return new A1(this.a, this.b, orderDetailFragment);
        }

        private C2317z1(C2186a c2186a, J1 j1) {
            this.a = c2186a;
            this.b = j1;
        }
    }

    /* JADX INFO: renamed from: y7.c$z2, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class C2318z2 implements D5.a {
        private final C2186a a;
        private final C2314y2 b;

        @Override // dagger.android.a.InterfaceC0080a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public D5 a(PriorityPassConfirmFragment priorityPassConfirmFragment) {
            g.b(priorityPassConfirmFragment);
            return new A2(this.a, this.b, priorityPassConfirmFragment);
        }

        private C2318z2(C2186a c2186a, C2314y2 c2314y2) {
            this.a = c2186a;
            this.b = c2314y2;
        }
    }

    /* JADX INFO: compiled from: DaggerApplicationComponent.java */
    private static final class z3 implements InterfaceC1729j7 {
        private final C2186a a;
        private final z3 b;
        private h<androidx.lifecycle.I> c;
        private h<TpsTicketSelectActivity> d;
        private h e;
        private h<androidx.lifecycle.K.b> f;
        private h<TpsTicketSelectScreenStore> g;
        private h<x8.H3> h;

        private void b(B7 b9, TpsTicketSelectActivity tpsTicketSelectActivity) {
            this.c = p015f7.c.c(E7.a(b9, this.a.V));
            this.d = e.a(tpsTicketSelectActivity);
            f fVarB = f.b(2).c(BaseScreenStore.class, this.a.W).c(TpsTicketSelectScreenStore.class, this.c).b();
            this.e = fVarB;
            jp.tokyodisneyresort.portalapp.di.modules.B0 b0A = jp.tokyodisneyresort.portalapp.di.modules.B0.a(fVarB);
            this.f = b0A;
            this.g = p015f7.c.c(D7.a(b9, this.d, b0A));
            this.h = p015f7.c.c(C7.a(b9, this.a.z1, this.a.L1));
        }

        /* JADX WARN: Multi-variable type inference failed */
        private TpsTicketSelectActivity d(TpsTicketSelectActivity tpsTicketSelectActivity) {
            r0.m(tpsTicketSelectActivity, f());
            r0.f(tpsTicketSelectActivity, this.a.u1());
            r0.a(tpsTicketSelectActivity, (d) this.a.V.get());
            r0.k(tpsTicketSelectActivity, (NewsStoreWrapper) this.a.N0.get());
            r0.i(tpsTicketSelectActivity, (x8.R2) this.a.Q0.get());
            r0.j(tpsTicketSelectActivity, (q) this.a.R0.get());
            r0.d(tpsTicketSelectActivity, (BaseFastPassStoreWrapper) this.a.S0.get());
            r0.b(tpsTicketSelectActivity, (x8.d) this.a.e1.get());
            r0.c(tpsTicketSelectActivity, (q) this.a.f1.get());
            r0.e(tpsTicketSelectActivity, this.a.u1());
            r0.h(tpsTicketSelectActivity, (LocationStoreWrapper) this.a.g1.get());
            r0.l(tpsTicketSelectActivity, (UserStoreWrapper) this.a.h1.get());
            r0.g(tpsTicketSelectActivity, (p069w7.U) this.a.k1.get());
            sa.o.c(tpsTicketSelectActivity, this.g.get());
            sa.o.a(tpsTicketSelectActivity, this.h.get());
            sa.o.b(tpsTicketSelectActivity, (d) this.a.V.get());
            return tpsTicketSelectActivity;
        }

        private Map<Class<? extends androidx.lifecycle.I>, b<androidx.lifecycle.I>> e() {
            return AbstractC1926u.n(BaseScreenStore.class, this.a.W, TpsTicketSelectScreenStore.class, this.c);
        }

        private androidx.lifecycle.K.b f() {
            return jp.tokyodisneyresort.portalapp.di.modules.B0.c(e());
        }

        @Override // dagger.android.a
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void a(TpsTicketSelectActivity tpsTicketSelectActivity) {
            d(tpsTicketSelectActivity);
        }

        private z3(C2186a c2186a, B7 b9, TpsTicketSelectActivity tpsTicketSelectActivity) {
            this.b = this;
            this.a = c2186a;
            b(b9, tpsTicketSelectActivity);
        }
    }

    public static C2275p a() {
        return new C2275p();
    }
}
