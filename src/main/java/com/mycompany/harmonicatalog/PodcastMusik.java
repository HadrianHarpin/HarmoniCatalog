package com.mycompany.harmonicatalog;

public class PodcastMusik extends KaryaMusik implements DapatDibagikan {
    private String namaHost;
    private int nomorEpisode;

    public PodcastMusik(String judul, String artis, int tahunRilis, String genre, String namaHost, int nomorEpisode) throws Exception {
        super(judul, artis, tahunRilis, genre);
        this.namaHost = namaHost;
        setNomorEpisode(nomorEpisode);
    }

    public String getNamaHost() {
        return namaHost;
    }

    public void setNamaHost(String namaHost) {
        this.namaHost = namaHost;
    }

    public int getNomorEpisode() {
        return nomorEpisode;
    }

    public void setNomorEpisode(int nomorEpisode) throws Exception {
        if (nomorEpisode > 0) {
            this.nomorEpisode = nomorEpisode;
        } else {
            throw new Exception("Nomor episode podcast harus lebih dari 0!");
        }
    }

    @Override
    public void putarPratinjau() {
        System.out.println(" -> [PODCAST EPISODE] Memutar Eps #" + nomorEpisode + " bersama host " + namaHost + " - Topik: " + getJudul());
    }

    @Override
    public void tampilkanInfo() {
        super.tampilkanInfo();
        System.out.printf(" Tipe: PODCAST (Eps %d) | Host: %-13s |%n", nomorEpisode, namaHost);
    }

    @Override
    public void hitungEstimasiPendapatan() {
        System.out.println(" -> [Info Royalti] Pendapatan Podcast dihitung dari sponsor iklan per episode.");
    }

    @Override
    public void bagikanKeSosmed(String platformSosmed) {
        System.out.println(" -> [Share] Episode podcast '" + getJudul() + "' (Host: " + namaHost + ") berhasil dibagikan ke " + platformSosmed + ".");
    }
    
    @Override
    public String getInfoTeks() {
        return String.format("[Podcast] %s - %s (%d) | %s | Eps #%d | Host: %s",
                getJudul(), getArtis(), getTahunRilis(), getGenre(), nomorEpisode, namaHost);
    }
}