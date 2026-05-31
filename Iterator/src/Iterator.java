public interface Iterator {
    boolean hasMore();
    String getNext();
}

interface IterableCollection{
    Iterator createIterator();
}

class BookShelf implements IterableCollection{
    private String[] books;

    public BookShelf(String[] books){
        this.books = books;
    }

    public String[] getBooks(){
        return books;
    }


    @Override
    public Iterator createIterator() {
        return new BookShelfIterator(this);
    }
}

class BookShelfIterator implements Iterator{
    private BookShelf bookShelf;
    private int currentIndex = 0;

    public BookShelfIterator(BookShelf bookShelf){
        this.bookShelf = bookShelf;
    }


    @Override
    public boolean hasMore() {
        return currentIndex < bookShelf.getBooks().length;
    }

    @Override
    public String getNext() {
        if(this.hasMore()){
            String book = bookShelf.getBooks()[currentIndex];
            currentIndex++;
            return book;
        }
        return null;
    }
}
