// 1. Product: Ortak Arayüz
public interface DataBaseConnection {
    void connect();
}

// 2. Concrete Products: Gerçek Uygulamalar
class PostgresConnection implements DataBaseConnection{

    @Override
    public void connect() {
        System.out.println("PostgreSQL veritabanına bağlanılıyor...");
    }
}

class MySqlConnection implements DataBaseConnection{

    @Override
    public void connect() {
        System.out.println("MySQL veritabanına bağlanılıyor...");
    }
}

// 3. Creator: Soyut Fabrika Sınıfı

abstract class DatabaseFactory {
    // Factory Method
    public abstract DataBaseConnection createConnection();

    // someOperation() - Üretilen nesneyi kullanana temel mantık
    public void executeQuery(){
        DataBaseConnection connection = createConnection();
        connection.connect();
        System.out.println("Sorgu çalıştırıldı.");
    }

}

// 4. Concrete Creators: Neyi üreteceğine karar veren alt sınıflar

class PostgresFactory extends DatabaseFactory{

    @Override
    public DataBaseConnection createConnection() {
        return new PostgresConnection();
    }
}

class MySqlFactory extends DatabaseFactory{

    @Override
    public DataBaseConnection createConnection() {
        return new MySqlConnection();
    }
}

