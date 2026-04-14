package repository;

import state.ContactState;
import vo.Contact;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public class ContactRepository {
    private final ContactState state;

    public ContactRepository(ContactState state) {
        this.state = state;
    }

    public void save(Long id, Contact contact) {
        System.out.println("[ContactRepository.save()]");
        state.getStore().put(id, contact);
        state.increaseId();
        System.out.println("추가되었습니다.");
    }

    public Map<Long, Contact> findAll() {
        System.out.println("[ContactRepository.findAll()]");
        return state.getStore();
    }

    public Optional<Contact> findById(Long id) {
        for(Long key : state.getStore().keySet()){
            Contact contact = state.getStore().get(key);
            return Optional.of(contact);
        }

        return Optional.empty();
    }

    public Map<Long, Contact> search(String name) {
        Map<Long, Contact> searchResult = new HashMap<>();
        for (Long key : state.getStore().keySet()) {
            Contact contact = state.getStore().get(key);
            if (contact.getName().contains(name)) {
                searchResult.put(key, contact);
            }
        }
        return searchResult;
    }

    public void delete(Long id) {
        for(Long key : state.getStore().keySet()){
            if(key == id) {
                state.getStore().remove(id);
                System.out.println("삭제되었습니다.");
                return;
            }
        }
    }
}
